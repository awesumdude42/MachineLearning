package layer;

import activation.Activation;
import neurons.HiddenNeuron;
import neurons.InputNeuron;
import neurons.Neuron;
import vector.NeuronVector;
import vector.WeightMatrix;
import vector.WeightVector;
import weight.Weight;

public class Layer {

    private NeuronVector neurons;
    private LayerType type;
    private WeightMatrix startWeights;
    private WeightMatrix endWeights;
    public Layer(LayerType type, NeuronVector neurons){

        this.type = type;
        this.neurons = neurons;

        startWeights = WeightMatrix.empty();
        endWeights = WeightMatrix.empty();

        for(Neuron neuron: neurons.getList()){
            //add to startweights
            startWeights.add(neuron.getStartWeights());

            //add to endWeights
            endWeights.add(neuron.getEndWeights());
        }
    }


    //default NeuronVector methods

    public void setStartWeights(int index,WeightVector weights){
        neurons.setStartWeights(index,weights);
    }


    public void setStartWeight(int vectorIndex, Weight weight, int index){
        neurons.setStartWeight(vectorIndex,weight,index);
    }



    public WeightVector getStartWeights(int index){
        return neurons.getStartWeights(index);
    }


    public void setStartMultiplier(int vectorIndex,int index,double multiplier){
        neurons.setStartMultiplier(vectorIndex,index,multiplier);
    }


    public void setEndWeights(int index,WeightVector weights){
        neurons.setEndWeights(index,weights);
    }

    public void setEndMultiplier(int vectorIndex,int index, double multiplier){
        neurons.setStartMultiplier(vectorIndex,index,multiplier);
    }


    public void setEndWeight(int vectorIndex, Weight weight, int index){
        neurons.setEndWeight(vectorIndex, weight, index);
    }


    public WeightVector getEndWeights(int index){
        return neurons.getEndWeights(index);
    }


    //InputNeuron methods
    public double getInput(int index){
        if(type != LayerType.INPUT) {
            throw new IllegalArgumentException("Must be an input layer to run this method");
        }
        return ((InputNeuron) neurons.get(index)).getInput();
    }

    public void setInput(int index, int input){
        if(type != LayerType.INPUT) {
            throw new IllegalArgumentException("Must be an input layer to run this method");
        }
        ((InputNeuron) neurons.get(index)).setInput(input);
    }

    // HiddenNeuron / OutputNeuron methods


    public double getZ(int index){
        if(type == LayerType.INPUT) {
            throw new IllegalArgumentException("Must be an input layer to run this method");
        }
        return ((HiddenNeuron) neurons.get(index)).getZ();
    }


    public void setZ(int index,double Z){
        if(type == LayerType.INPUT) {
            throw new IllegalArgumentException("Must be an input layer to run this method");
        }
        ((HiddenNeuron) neurons.get(index)).setZ(Z);

        activate(index);
    }


    public void setZ(int index,double Z,boolean activating){
        if(type == LayerType.INPUT) {
            throw new IllegalArgumentException("Must be an input layer to run this method");
        }
        ((HiddenNeuron) neurons.get(index)).setZ(Z,activating);
    }


    public void activate(int index){
        if(type == LayerType.INPUT) {
            throw new IllegalArgumentException("Must be an input layer to run this method");
        }
        ((HiddenNeuron) neurons.get(index)).activate();
    }


    public Neuron get(int index){
        return neurons.get(index);
    }




}
