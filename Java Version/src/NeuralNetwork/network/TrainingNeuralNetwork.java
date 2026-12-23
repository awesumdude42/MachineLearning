package NeuralNetwork.network;

import NeuralNetwork.neurons.*;
import NeuralNetwork.vector.*;
import NeuralNetwork.activation.Activation;
import NeuralNetwork.activation.Activator;
import NeuralNetwork.layer.Layer;
import NeuralNetwork.layer.LayerType;
import neurons.*;
import vector.*;
import NeuralNetwork.weight.Weight;

import java.util.ArrayList;
import java.util.List;

public class TrainingNeuralNetwork extends TrainingNetworkBluerprint {

    private LayerVector layers;

    private Output latestOutput;

    OutputVector batchOutput;

    int queries;

    double cost;

    List<Double> batchCost;

    List<Double> expectedResults;

    List<List<Double>> batchExpectedResults;

    BackpropNeuron3d gradients;

    Activator activationMethod;



    public TrainingNeuralNetwork(int... layerLengths) {
        if (layerLengths.length < 2) throw new IllegalArgumentException("Please enter at least 2 Layer Lengths");


        expectedResults = new ArrayList<>(layerLengths[layerLengths.length - 1]);
        batchCost = new ArrayList<>();
        batchOutput = OutputVector.empty();
        batchExpectedResults = new ArrayList<>();
        this.queries = 0;
        activationMethod = Activator.RELU;

        //rewriting the constructor with a bunch of comments to make sure everything is right

        //first, initialize the layer Vector to hold the neurons

        layers = LayerVector.empty(); // able to be added to

        //add input layer

        //layer takes a vector of Neurons, so we are going to create a layer of neurons

        NeuronVector inputs = NeuronVector.empty();

        //each neuron has a weights array

        //loop through the amount of neurons in the input layer

        for (int i = 0; i < layerLengths[0]; i++) {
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

        layers.add(new Layer(LayerType.INPUT, inputs));


        //now, the hidden layers. The most complicated ones...

        //the hidden layers have two parts, the start and the end weights

        //the starts are the same process above, the ends will be different

        for (int l = 1; l < layerLengths.length - 1; l++) {
            //loop through each layer

            // layer's neuron vector
            NeuronVector neurons = NeuronVector.empty();


            for (int i = 0; i < layerLengths[l]; i++) {
                HiddenNeuron n;

                WeightVector start = WeightVector.empty();
                WeightVector end = WeightVector.empty();


                for (int j = 0; j < layerLengths[l + 1]; j++) {
                    Weight w = new Weight(i, j);
                    start.add(w);
                }

                //startVector is initialized, now for end

                //loop through neurons in previous layer's start vector

                for (int j = 0; j < layerLengths[l - 1]; j++) {
                    //loop through each weights in the neuron

                    Neuron prevN = layers.get(l - 1).getNeuron(j);


                    for (int w = 0; w < prevN.getStartWeights().length(); w++) {
                        if (prevN.getStartWeights().getEnd(w) == i) {
                            Weight weight = prevN.getStartWeights().get(w);
                            end.add(weight);
                        }
                    }
                }

                //now, start and end is created, we can add the weights to the neuron

                n = new HiddenNeuron(start, end);

                neurons.add(n);

            }

            //now, the neuronVector is fully made, add the layer

            layers.add(new Layer(LayerType.HIDDEN, neurons));


        }


        //now the output neurons


        //now, just add an output neuron

        NeuronVector outputs = NeuronVector.empty();

        for (int i = 0; i < layerLengths[layerLengths.length - 1]; i++) {
            OutputNeuron n;


            WeightVector end = WeightVector.empty();


            for (int j = 0; j < layerLengths[layerLengths.length - 2]; j++) {


                Neuron prevN = layers.get(layerLengths.length - 2).getNeuron(j);


                for (int w = 0; w < prevN.getStartWeights().length(); w++) {
                    if (prevN.getStartWeights().getEnd(w) == i) {
                        Weight weight = prevN.getStartWeights().get(w);
                        end.add(weight);
                    }
                }
            }

            n = new OutputNeuron(end);
            outputs.add(n);

        }

        //init output layer

        layers.add(new Layer(LayerType.OUTPUT, outputs));

        calculate(); // calculate with empty inputs to init the Output class
    }


    @Override
    public void calculate() { // calculates with [0,0,0,...,0], length of input neurons

        int length = layers.get(0).getNeurons().length();
        double[] inputs = new double[length];

        for (int i = 0; i < length; i++) {
            inputs[i] = 0;
        }

        calculate(inputs);
    }


    @Override
    public void calculate(double... inputs) {
        //forward propagation

        //make sure the number of inputs is correct
        if (inputs.length != layers.get(0).getNeurons().length())
            throw new IllegalArgumentException("Make sure the amount of Inputs is the same as the amount of input Neurons");

        //loop through each neuron in the input layer and update the inputs

        Layer input = layers.get(0);
        for (int i = 0; i < input.getNeurons().length(); i++) {
            ((InputNeuron) input.getNeuron(i)).setInput(inputs[i]);
        }

        //loop through all of the layers besides the input layer
        for (int i = 1; i < layers.length(); i++) {
            NeuronVector prevNeurons = layers.get(i - 1).getNeurons();

            //call the amazing calculate weighted sums in the layers Vector

            //prev neurons is the neuronVector of previous layer, i is the index of the current layer,and then it calculates :)
            layers.setWeightedSums(prevNeurons, i);
        }

        //now set the output, index of highest thing
        int index = 0;
        double max = Double.NEGATIVE_INFINITY;
        double[] results = new double[layers.get(layers.length() - 1).getNeurons().length()];

        //loop through each
        for (int i = 0; i < layers.get(layers.length() - 1).getNeurons().length(); i++) {
            if (((OutputNeuron) layers.get(layers.length() - 1).getNeuron(i)).getA() > max) {
                max = ((OutputNeuron) layers.get(layers.length() - 1).getNeuron(i)).getA();
                index = i;
            }
            results[i] = ((OutputNeuron) layers.get(layers.length() - 1).getNeuron(i)).getA();
        }

        latestOutput = new Output(index, results, inputs);
        batchOutput.add(latestOutput);

    }


    @Override
    public void training() {
        if (expectedResults == null)
            throw new IllegalCallerException("Make sure you have set the expected results before calling the 'adjust'");

        calculateCost(); // make sure cost is up to date

        BackpropNeuronMatrix gradient = BackpropNeuronMatrix.empty();



        //TODO add learning rate
        //TODO make sure all of the indices are right
        //TODO add biases
        //TODO make everything update at the end


        //3d array of the Vs
        //List<List<List<Double>>> V = new ArrayList<>(layers.length());
        ChainVector V = new ChainVector(layers);
        //looping through weights first, then we will go through biases first

        // the first thing we need to is loop through all of the layers backwards :P

        int layerLength = layers.length();
        for (int l = layerLength - 1; l > 0; l--) {// loop through output layer through
            Layer currentLayer = layers.get(l);
            //loop through each neuron

            //each layer will have a BackpropNeuronVector

            BackpropNeuronVector layerGradient = BackpropNeuronVector.empty();

            for (int n = 0; n < currentLayer.getNeurons().length(); n++) {

                //now, we need to set all of values!
                //loop through the weights
                // Each neuron will have its own backpropNeuron
                BackpropNeuron trainingNeuron;
                double[] trainingW = new double[currentLayer.getNeuron(n).getEndWeights().length()]; // weight
                double trainingB = 0; // bias


                for (int i = 0; i < currentLayer.getNeuron(n).getEndWeights().length(); i++) {
                    //make sure that currentLayer is output, otherwise we need other equation
                    if (currentLayer.getType() == LayerType.OUTPUT) {

                        Weight w = currentLayer.getNeuron(n).getEndWeights().get(i);
                        //find v
                        //consists of dA/dZ * dC/dA
                        // this is the activation' times 2(A-Y)
                        //the derivative of the sigmoid is
                        //a * (1 - a) of each neuron, calculated by the Activation class
                        OutputNeuron neuron = ((OutputNeuron) currentLayer.getNeuron(n));
                        double v = Activation.getDerivative(neuron.getA(),activationMethod) * (2 * (neuron.getA() - expectedResults.get(n)));
                        //add it to the V array
                        V.setV(l, n, i, v);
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

                        trainingW[i] = w.getMultiplier() - derivative;

                        //now that trainingW is set, we need to set trainingB

                        //the biases are calculated pretty similar to weights.
                        // the only difference in the equation is dZ/dW
                        // now, it becomes dZ/dB
                        //dZ/dB is just 1, so the equation for the output neuron is v because v is
                        // dA/dZ * dA/dC

                        trainingB = v;

                    } else {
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

                        for (int j = 0; j < next.getEndWeights().length(); j++) {
                            // now, add the sums of all of this!
                            sum += w.getMultiplier() * V.getV(l + 1, w.getEnd(), j);
                        }

                        // so now we need dZ/dW and dA/dZ

                        //dA/dZ is the derivative of the activation of the end neuron

                        double dATOdZ = Activation.getDerivative(((HiddenNeuron) current).getA(),activationMethod);

                        //dZ/dW is the previous neuron's activation

                        Layer penultimate = layers.get(l - 1);
                        Neuron prevNeuron = penultimate.getNeuron(w.getStart());
                        double weightDerivative = penultimate.getType() == LayerType.INPUT ?
                                ((InputNeuron) prevNeuron).getInput() :
                                ((HiddenNeuron) prevNeuron).getA();

                        //now, calculate V

                        double v = dATOdZ * sum;
                        V.setV(l, n, i, v);

                        double derivative = weightDerivative * v;

                        trainingW[i] = w.getMultiplier() - derivative;

                        //trainingB is just v, because it is the entire equation except the dZ/DW

                        trainingB = v;
                    }
                }

                //after the trainingW and trainingB have been set, we can create a new BackpropNeuron
                //check if the type of this layer is OUTPUT


                trainingNeuron = new BackpropNeuron(n,l,trainingW,trainingB);
                //add trainingNeuron to the layer

                layerGradient.add(trainingNeuron);
            }
            //at the end of each layer loop, we can add the layerGradient to the entire gradient
            gradient.add(layerGradient);
        }
        //after the layers are looped through, we can add the gradient to the gradients 3d array.
        this.gradients.add(gradient);
    }

    public void adjust(){
        //the adjust function is what actually causes the backpropagation to work properly
        //we dont need to use the descentMethod, because it will be figured out based on the length of the gradients 3d array
        //if the gradients 3d array is of length one, we can figure out that this is stochastic gradient descent.

        //now, let's write the code for this

        if(gradients.isEmpty()){
            throw new IllegalCallerException("You cannot call the adjust method before calling the training method");
        }

        if(gradients.length() == 1) {
            BackpropNeuronMatrix gradient = gradients.get(0);

            //now that we know that this is stochastic, we can loop through every layer
            for(int l = gradient.length() - 1; l > 0; l--){
                BackpropNeuronVector currentBPLayer = gradient.get(l);
                Layer currentLayer = layers.get(l);

                //loop through all neurons
                for(int n = 0; n < currentBPLayer.length(); n++){
                    BackpropNeuron currentBPNeuron = currentBPLayer.get(l);
                    HiddenNeuron currentNeuron = (HiddenNeuron)currentLayer.getNeuron(n);

                    // set the bias of the neuron
                    currentNeuron.setBias(currentBPNeuron.getBias());

                    //now, we have set the neurons, then we need to set the weights

                    for(int w = 0; w < currentBPNeuron.getWeights().length; w++){
                        //time to update the weights!
                        double multiplier = currentBPNeuron.getWeights()[w];

                        //now, we need to set the multiplier of the current neuron's endweights
                        currentNeuron.getEndWeights().setMultiplier(w,multiplier);
                    }
                }
            }
        }else{
            //now, for batch based

            BackpropNeuronMatrix trueGradientVector = BackpropNeuronMatrix.empty();

            // so, now we need to initialize the gradient vector

            for(int l = layers.length() - 1; l > 0; l--){
                trueGradientVector.add(BackpropNeuronVector.empty());

                Layer layer = layers.get(l);

                for(int n = 0; n < layer.getNeurons().length(); n++){
                    //loop through weights to init it
                    double[] weights = new double[layer.getNeuron(n).getEndWeights().length()];
                    for(int w = 0; w < weights.length; w++){
                        weights[w] = 0;
                    }

                    trueGradientVector.get(l).add(new BackpropNeuron(n,l,weights,0));
                }
            }
            //the trueGradientVector is now properly initialized, now, loop through each gradient and get the averages

            //loop through the gradients

            for(int g = 0; g < gradients.length(); g++){
                BackpropNeuronMatrix gradient = gradients.get(g);

                //now, loop through the layers

                for(int l = gradient.length() - 1; l > 0; l--){
                    BackpropNeuronVector layer = gradient.get(l);

                    //loop through neurons in this layer

                    for(int n = 0; n < layer.length(); n++){
                        BackpropNeuron neuron = layer.get(n);

                        //now we have our neuron, we can calculate our bias

                        double newBias = trueGradientVector.getBias(n,l) + neuron.getBias();

                        double[] newWeights = new double[neuron.getWeights().length];

                        for(int w = 0; w < newWeights.length; w++){
                            newWeights[w] = trueGradientVector.getWeights(n,l)[w] + neuron.getWeights()[w];
                        }

                        //now, we have set the newWeights, and newBias, we can set the sum now

                        trueGradientVector.get(l).set(n, new BackpropNeuron(n,l,newWeights,newBias));
                    }
                }
            }

            //now, our sums have been calculated. Now, we need to calculate average!

            //loop through each neuron

            for(int l = trueGradientVector.length() - 1; l > 0; l--){
                BackpropNeuronVector layer = trueGradientVector.get(l);
                for(int n = 0; n < layer.length(); n++){
                    BackpropNeuron neuron = layer.get(n);

                    double finalBias = neuron.getBias()/gradients.length();

                    double[] finalWeights = new double[neuron.getWeights().length];

                    for(int w = 0; w < finalWeights.length; w++){
                        finalWeights[w] = neuron.getWeights()[w]/gradients.length();
                    }

                    //now, finally, update the trueGradient Vector with all the correct values

                    trueGradientVector.get(l).set(n,new BackpropNeuron(n,l,finalWeights,finalBias));
                }
            }


            //SOOOO, our true gradient vector is finally up to date with the average values!

            //now, let's update the true values of the neurons

            //one final loop through the vector.

            for(int l = layers.length() - 1; l > 0; l--){
                Layer layer = layers.get(l);

                //loop through the neurons in the layer

                for(int n = 0; n < layer.getNeurons().length();  n ++){
                    HiddenNeuron neuron = (HiddenNeuron) layer.getNeuron(n);

                    //now, we can set the new values
                    neuron.setBias(trueGradientVector.getBias(n,l));

                    //loop through each weight
                    for(int w = 0; w < neuron.getEndWeights().length(); w++){
                        neuron.getEndWeights().setMultiplier(w,trueGradientVector.getWeights(n,l)[w]);
                    }
                }
            }
        }
        //now, the valuues have been updated, whether stochastic, or batch based, now, let's clear everything up, so
        //that we are able to start the training loop again

        clear();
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
    public void setExpectedResults(double... results) {
        for (int i = 0; i < results.length; i++) {
            expectedResults.set(i, results[i]);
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
    public Output getOutput(int index){
        return batchOutput.get(index);
    }

    //not implemented yet
    @Override
    public boolean reachedMinima() {
        return false;
    }


    @Override
    public double getCost() {
        calculateCost();
        return cost;
    }

    public double getCost(int index) {
        return batchCost.get(index);
    }

    private void calculateCost() {
        //set cost to 0 to restart
        cost = 0;
        if (!expectedResults.isEmpty()) {
            //add up all of the square of differences
            for (int i = 0; i < layers.get(layers.length() - 1).getNeurons().length(); i++) {
                cost +=
                        Math.pow(
                                (((OutputNeuron) (layers.get(layers.length() - 1).getNeuron(i))).getA() - expectedResults.get(i)),
                                2
                        );
            }
        }

        //add cost to batch cost
        batchCost.add(cost);
    }

    private void clear() {
        batchCost = new ArrayList<>();
        batchExpectedResults = new ArrayList<>();
        batchOutput = OutputVector.empty();
        gradients = BackpropNeuron3d.empty();
    }


    @Override
    public Activator getActivationMethod() {
        return activationMethod;
    }

    @Override
    public void setActivationMethod(Activator method) {
        this.activationMethod = method;
        for(int l = layers.length() - 1; l > 0; l--){
            layers.get(l).setActivationMethod(activationMethod);
        }
    }
}


