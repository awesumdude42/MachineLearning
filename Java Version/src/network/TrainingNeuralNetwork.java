package network;

import activation.Activation;
import layer.Layer;
import layer.LayerType;
import neurons.HiddenNeuron;
import neurons.InputNeuron;
import neurons.Neuron;
import neurons.OutputNeuron;
import vector.LayerVector;
import vector.NeuronVector;
import vector.WeightVector;
import weight.Weight;

import java.util.ArrayList;
import java.util.List;

public class TrainingNeuralNetwork extends TrainingNetworkBluerprint{

    private DescentMethod method = DescentMethod.STOCHASTIC;

    private LayerVector layers;

    private Output latestOutput;

    OutputVector batchOutput;

    int queries;

    double cost;

    List<Double> batchCost;

    List<Double> expectedResults;

    List<List<Double>> batchExpectedResults;



    public TrainingNeuralNetwork(int... layerLengths){
        if(layerLengths.length < 2) throw new IllegalArgumentException("Please enter at least 2 Layer Lengths");


        expectedResults = new ArrayList<>(layerLengths[layerLengths.length - 1]);
        batchCost = new ArrayList<>();
        batchOutput = OutputVector.empty();
        batchExpectedResults = new ArrayList<>();
        this.queries = 0;

        //rewriting the constructor with a bunch of comments to make sure everything is right

        //first, initialize the layer Vector to hold the neurons

        layers = LayerVector.empty(); // able to be added to

        //add input layer

        //layer takes a vector of Neurons, so we are going to create a layer of neurons

        NeuronVector inputs = NeuronVector.empty();

        //each neuron has a weights array

        //loop through the amount of neurons in the input layer

        for(int i = 0; i < layerLengths[0]; i++) {
            InputNeuron n; // a null neuron for now

            // each input neuron only has start weights. the weights are influenced through the
            // next layer's weights

            WeightVector weights = WeightVector.empty();

            // loop through the number of neurons in the next layer

            for (int j = 0; j < layerLengths[1]; j++) {
                //ad weights to the vector
                Weight w = new Weight(i, j); //take start index and end index
                weights.add(w);
            }

            //now that the weights have been added, we can create the neuron

            n = new InputNeuron(weights);

            //then, add this neuron to the neuronVector
            inputs.add(n);
        }

        //once our input vector is fully initialized, we add this to the layer vector

        layers.add(new Layer(LayerType.INPUT,inputs));



        //now, the hidden layers. The most complicated ones...

        //the hidden layers have two parts, the start and the end weights

        //the starts are the same process above, the ends will be different

        for(int l = 1; l < layerLengths.length - 1; l++){
            //loop through each layer

            // layer's neuron vector
            NeuronVector neurons = NeuronVector.empty();


            for(int i = 0; i < layerLengths[l]; i++) {
                HiddenNeuron n;

                WeightVector start = WeightVector.empty();
                WeightVector end = WeightVector.empty();


                for (int j = 0; j < layerLengths[l + 1]; j++) {
                    Weight w = new Weight(i, j);
                    start.add(w);
                }

                //startVector is initialized, now for end

                //loop through neurons in previous layer's start vector

                for(int j = 0; j < layerLengths[l - 1]; j ++){
                    //loop through each weights in the neuron

                    Neuron prevN = layers.get(l - 1).getNeuron(j);


                    for(int w = 0; w < prevN.getStartWeights().length(); w++){
                        if(prevN.getStartWeights().getEnd(w) == i){
                            Weight weight = prevN.getStartWeights().get(w);
                            end.add(weight);
                        }
                    }
                }

                //now, start and end is created, we can add the weights to the neuron

                n = new HiddenNeuron(start,end);

                neurons.add(n);

            }

            //now, the neuronVector is fully made, add the layer

            layers.add(new Layer(LayerType.HIDDEN,neurons));


        }


        //now the output neurons


        //now, just add an output neuron

        NeuronVector outputs = NeuronVector.empty();

        for(int i = 0; i < layerLengths[layerLengths.length - 1]; i++) {
            OutputNeuron n;


            WeightVector end = WeightVector.empty();



            for(int j = 0; j < layerLengths[layerLengths.length - 2]; j ++){


                Neuron prevN = layers.get(layerLengths.length - 2).getNeuron(j);


                for(int w = 0; w < prevN.getStartWeights().length(); w++){
                    if(prevN.getStartWeights().getEnd(w) == i){
                        Weight weight = prevN.getStartWeights().get(w);
                        end.add(weight);
                    }
                }
            }

            n = new OutputNeuron(end);
            outputs.add(n);

        }

        //init output layer

        layers.add(new Layer(LayerType.OUTPUT,outputs));

        calculate(); // calculate with empty inputs to init the Output class
    }



    @Override
    public void calculate() { // calculates with [0,0,0,...,0], length of input neurons

        int length = layers.get(0).getNeurons().length();
        double[] inputs  = new double[length];

        for(int i = 0; i < length; i++){
            inputs[i] = 0;
        }

        calculate(inputs);
    }


    @Override
    public void calculate(double... inputs) {
        //forward propagation

        //make sure the number of inputs is correct
        if(inputs.length != layers.get(0).getNeurons().length())
            throw new IllegalArgumentException("Make sure the amount of Inputs is the same as the amount of input Neurons");

        //loop through each neuron in the input layer and update the inputs

        Layer input = layers.get(0);
        for(int i = 0; i < input.getNeurons().length(); i++){
            ((InputNeuron)input.getNeuron(i)).setInput(inputs[i]);
        }

        //loop through all of the layers besides the input layer
        for(int i = 1; i < layers.length(); i++){
            NeuronVector prevNeurons = layers.get(i - 1).getNeurons();

            //call the amazing calculate weighted sums in the layers Vector

            //prev neurons is the neuronVector of previous layer, i is the index of the current layer,and then it calculates :)
            layers.setWeightedSums(prevNeurons,i);
        }

        //now set the output, index of highest thing
        int index = 0;
        double max = Double.NEGATIVE_INFINITY;
        double[] results = new double[layers.get(layers.length() - 1).getNeurons().length()];

        //loop through each
        for(int i = 0; i < layers.get(layers.length() - 1).getNeurons().length(); i++){
            if(((OutputNeuron)layers.get(layers.length() - 1).getNeuron(i)).getA() > max){
                max = ((OutputNeuron)layers.get(layers.length() - 1).getNeuron(i)).getA();
                index = i;
            }
            results[i] = ((OutputNeuron)layers.get(layers.length() - 1).getNeuron(i)).getA();
        }

        latestOutput = new Output(index,results,inputs);
        batchOutput.add(latestOutput);

    }



    @Override
    public void adjust() {
        if(expectedResults == null)
            throw new IllegalCallerException("Make sure you have set the expected results before calling the 'adjust'");

        calculateCost(); // make sure cost is up to date
        // now there are two different things
        //stochatic, and batch based.
        // the method will be outlined in the class hierarchy.md file and I will "explaining" as the code is written'

        switch(method){
            //TODO add learning rate
            //TODO make sure all of the indices are right
            //TODO add biases
            //TODO make everything update at the end
            case STOCHASTIC ->{
                //we are writing stochastic code first!

                //3d array of the Vs
                //List<List<List<Double>>> V = new ArrayList<>(layers.length());
                ChainVector V = new ChainVector(layers);
                //looping through weights first, then we will go through biases first

                // the first thing we need to is loop through all of the layers backwards :P

                int layerLength = layers.length();
                for(int l = layerLength - 1; l > 0; l--){// loop through output layer through
                    Layer currentLayer = layers.get(l);
                    //loop through each neuron

                    for(int n = 0; n < currentLayer.getNeurons().length();n++){

                        //now, we need to set all of values!
                        //loop through the weights
                        for(int i = 0; i < currentLayer.getNeuron(n).getEndWeights().length();i++){
                            //stochastic, so we can adjust weight right now, and store the v
                            // calculate the v
                            //make sure that this is output, otherwise we need other equation
                            if(currentLayer.getType() == LayerType.OUTPUT) {

                                Weight w = currentLayer.getNeuron(n).getEndWeights().get(i);
                                //consists of dA/dZ * dC/dA
                                // this is the activation' times 2(A-Y)
                                //the derivative of the sigmoid is
                                OutputNeuron neuron = ((OutputNeuron) currentLayer.getNeuron(n));
                                double v = Activation.getDerivative(neuron.getA()) * (2 * (neuron.getA() - expectedResults.get(n)));
                                //add it to the V array
                                V.setV(l,n,i,v);
                                //now let's update the value of the weight
                                //this is dZ/dW
                                // the value of this derivative is the previous neuron it connects to
                                // this is the start index of the weight
                                Layer penultimate = layers.get(l - 1);
                                Neuron prevNeuron = penultimate.getNeuron(w.getStart());

                                //now that we have the neuron this weight connects to, we can calculate the derivative!
                                // the prev layer can either be input or hidden

                                double weightDerivative = penultimate.getType() == LayerType.INPUT ?
                                        ((InputNeuron) prevNeuron).getInput() :
                                        ((HiddenNeuron) prevNeuron).getA();

                                double derivative = weightDerivative * v;

                                //now, update the weight's multiplier
                                w.setMultiplier(w.getMultiplier() - derivative);

                            }else{
                                // now we have to get the backprop of the previous layers. This is WAY more complicated
                                // because of the chain rule
                                //I will document every single part of the thing

                                //first ,we need to get the derivatives

                                //dZ/dW * dA/dZ * summ(dZ_(l + 1)/dA * v)
                                //       |______________________________|
                                //                     v of this weight

                                //now, we need to do this!

                                //loop through all the weights

                                Weight w = currentLayer.getNeuron(n).getEndWeights().get(i); // our current weight

                                //let's do V first T-T

                                Neuron current = currentLayer.getNeuron(n);
                                double sum = 0;
                                Neuron next = layers.get(l + 1).getNeuron(w.getEnd()); /// get the connecting neuron
                                //loop through the weights of n_(l+1)

                                for(int j = 0; j < next.getEndWeights().length(); j++){
                                    // now, add the sums of all of this!
                                    sum += w.getMultiplier() * V.getV(l + 1,w.getEnd(),j);
                                }

                                // so now we need dZ/dW and dA/dZ

                                //dA/dZ is the derivative of the activation of the end neuron

                                double dATOdZ = Activation.getDerivative(((HiddenNeuron)current).getA());

                                //dZ/dW is the previous neuron's activation

                                Layer penultimate = layers.get(l - 1);
                                Neuron prevNeuron = penultimate.getNeuron(w.getStart());
                                double weightDerivative = penultimate.getType() == LayerType.INPUT ?
                                        ((InputNeuron) prevNeuron).getInput() :
                                        ((HiddenNeuron) prevNeuron).getA();

                                //now, calculate V

                                double v = dATOdZ * sum;
                                V.setV(l,n,i,v);

                                double derivative = weightDerivative * v;


                                w.setMultiplier(w.getMultiplier() - derivative);
                            }
                        }
                    }

                }
            }
        }
    }

    @Override
    public void inference() {
        throw new IllegalCallerException("You cannot call the 'inference' method from the training network. Call 'calculate' instead");
    }


    @Override
    public int getQueries() {
        return queries;
    }

    @Override
    public void addQueries(int num) {
        queries += num;
    }

    @Override
    public void setExpectedResults(double...results) {
        for(int i = 0; i < results.length; i++){
            expectedResults.set(i,results[i]);
        }
        batchExpectedResults.add(expectedResults);
        calculateCost();
    }

    @Override
    public Layer get(int index) {
        return layers.get(index);
    }

    @Override
    public Output getOutput() {
        return latestOutput;
    }

    //not implemented yet
    @Override
    public boolean reachedMinima() {
        return false;
    }


    @Override
    public double getCost(){
        calculateCost();
        return cost;
    }

    public double getCost(int index){
        return batchCost.get(index);
    }

    private void calculateCost(){
        //set cost to 0 to restart
        cost = 0;
        if(!expectedResults.isEmpty()){
            //add up all of the square of differences
            for(int i = 0; i < layers.get(layers.length() - 1).getNeurons().length(); i++){
                cost +=
                    Math.pow(
                        (((OutputNeuron)(layers.get(layers.length() - 1).getNeuron(i))).getA() - expectedResults.get(i)),
                        2
                    );
            }
        }

        //add cost to batch cost
        batchCost.add(cost);
    }

    public void clearCostBatch(){
        batchCost = new ArrayList<>();
        batchExpectedResults = new ArrayList<>();
        batchOutput = OutputVector.empty();
    }

    public void setMethod(DescentMethod method){
        this.method = method;
    }

    public DescentMethod getMethod(){
        return this.method;
    }


}


