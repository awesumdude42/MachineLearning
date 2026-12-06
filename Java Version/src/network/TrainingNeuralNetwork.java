package network;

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

public class TrainingNeuralNetwork extends TrainingNetworkBluerprint{


    private LayerVector layers;

    private Output output;

    int queries;

    double cost;

    double[] expectedResults;

    public TrainingNeuralNetwork(int... layerLengths){
        if(layerLengths.length < 2) throw new IllegalArgumentException("Please enter at least 2 Layer Lengths");

        this.queries = 0;
        layers = LayerVector.empty();
        // create start Layer

        NeuronVector start = NeuronVector.empty();
        for(int i = 0; i <layerLengths[0];i++){
            Neuron neuron;
            WeightVector startWeights = WeightVector.empty();
            //loop through all of the weights
            for(int j = 0; j < layerLengths[1]; j++){//index of end neuron
                startWeights.add(new Weight(i,j));
            }
            neuron = new InputNeuron(startWeights);
            start.add(neuron);
        }

        layers.add(new Layer(LayerType.INPUT,start));

        //loop through the hidden layers

        for (int i = 1; i < layerLengths.length - 1; i++) {
            NeuronVector n = NeuronVector.empty();
            WeightVector startWeights = WeightVector.empty();
            WeightVector endWeights = WeightVector.empty();


            //assign endweights first

            // loop start indices
            for (int j = 0; j < layerLengths[i - 1]; j++) {
                //j is the start, i is end

                NeuronVector prevVector = layers.get(i - 1).getNeurons();

                //loop through neurons

                for (Neuron neuron : prevVector.getList()) {
                    if (neuron.getStartWeights().getEnd(i) == i && neuron.getStartWeights().getStart(i) == j) {
                        endWeights.add(neuron.getStartWeights().get(i));
                    }
                }
            }

            //assign start, same as input


            Neuron neuron;
            //loop through all of the weights
            for (int j = 0; j < layerLengths[i + 1]; j++) {//index of end neuron
                startWeights.add(new Weight(i, j));
            }
            neuron = new HiddenNeuron(startWeights,endWeights);
            n.add(neuron);

            layers.add(new Layer(LayerType.HIDDEN,n));

        }

        //output layer now

        Layer penultimate = layers.get(layerLengths.length - 2);

        //loop through the outputNeurons

        NeuronVector n = NeuronVector.empty();
        for(int i = 0; i < layerLengths[layers.length() - 1];i++){
            WeightVector endWeights = WeightVector.empty();
            //check if the indices match up
            for (int j = 0; j < penultimate.getNeurons().length(); j++) {

                NeuronVector prevVector = layers.get(i - 1).getNeurons();

                //loop through neurons

                for (Neuron neuron : prevVector.getList()) {
                    if (neuron.getStartWeights().getEnd(i) == i && neuron.getStartWeights().getStart(i) == j) {
                        endWeights.add(neuron.getStartWeights().get(i));
                    }
                }
                n.add(new OutputNeuron(endWeights));
            }
        }
        layers.add(new Layer(LayerType.OUTPUT,n));


        calculate(); // calculates for a basic [0,0,0,...,0] input for an initialization of the Output instance variable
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
        double max = Double.MIN_VALUE;
        double[] results = new double[layers.get(layers.length() - 1).getNeurons().length()];

        //loop through each
        for(int i = 0; i < layers.get(layers.length() - 1).getNeurons().length(); i++){
            if(((OutputNeuron)layers.get(layers.length() - 1).getNeuron(i)).getA() > max){
                max = ((OutputNeuron)layers.get(layers.length() - 1).getNeuron(i)).getA();
                index = i;
            }
            results[i] = ((OutputNeuron)layers.get(layers.length() - 1).getNeuron(i)).getA();
        }

        output = new Output(index,results,inputs);

    }


    @Override
    public void adjust() {
        if(expectedResults == null)
            throw new IllegalCallerException("Make sure you have set the expected results before calling the 'adjust'");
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
        this.expectedResults = results;

        cost = 12; // random ass number, need to create cost function
    }

    @Override
    public Layer get(int index) {
        return layers.get(index);
    }

    @Override
    public Output getOutput() {
        return output;
    }

    @Override
    public boolean reachedMinima() {
        return false;
    }


    public double getCost(){
        return cost;
    }
}
