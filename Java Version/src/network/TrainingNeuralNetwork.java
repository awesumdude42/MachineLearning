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


    LayerVector layers;


    public TrainingNeuralNetwork(int... layerLengths){
        if(layerLengths.length < 2) throw new IllegalArgumentException("Please enter at least 2 Layer Lengths");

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

        for(int i = 0; i < layerLengths[layers.length() - 1];i++){
            NeuronVector n = NeuronVector.empty();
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
            layers.add(new Layer(LayerType.OUTPUT,n));
        }

    }



    @Override
    public void calculate() { // calculates with [0,0,0,...,0], length of input neurons

    }

    @Override
    public void calculate(double... inputs) {

    }


    @Override
    public void adjust() {

    }

    @Override
    public void inference() {

    }

    @Override
    public int getQueries() {
        return 0;
    }

    @Override
    public void addQueries(int num) {

    }

    @Override
    public void setExpectedResults(double... results) {

    }

    @Override
    public Layer get(int index) {
        return null;
    }

    @Override
    public Output getOutput() {
        return null;
    }

    @Override
    public boolean reachedMinima() {
        return false;
    }


    public double getCost(){
        return 0;
    }
}
