package vector;

import layer.Layer;
import layer.LayerType;
import neurons.HiddenNeuron;
import neurons.InputNeuron;
import neurons.Neuron;
import weight.Weight;

public class LayerVector extends Vector<Layer>{

    /**
     * Constructor for LayerVector. Specify the initial length, and the
     * initial list. There doesn't need to be a full list according to
     * the length. All not given values are initialized to null to be reset later
     *
     * @param length  the initial length of the Vector
     * @param objects a list of the values passed initially
     */
    public LayerVector(int length, Layer... objects) {
        super(length, objects);
    }


    //default NeuronVector methods



    public void setStartWeights(int layerIndex, int index,WeightVector weights){
        this.get(layerIndex).setStartWeights(index,weights);
    }



    public void setStartWeight(int layerIndex,int vectorIndex, Weight weight, int index){
        this.get(layerIndex).setStartWeight(vectorIndex,weight,index);
    }



    public WeightVector getStartWeights(int layerIndex,int index){
        return this.get(layerIndex).getStartWeights(index);
    }



    public void setStartMultiplier(int layerIndex,  int vectorIndex,int index,double multiplier){
        this.get(layerIndex).setStartMultiplier(vectorIndex,index,multiplier);
    }



    public void setEndWeights(int layerIndex, int index,WeightVector weights){
        this.get(layerIndex).setEndWeights(index,weights);
    }


    public void setEndMultiplier(int layerIndex,int vectorIndex,int index, double multiplier){
        this.get(layerIndex).setEndMultiplier(vectorIndex,index,multiplier);
    }



    public void setEndWeight(int layerIndex,int vectorIndex, Weight weight, int index){
        this.get(layerIndex).setEndWeight(vectorIndex, weight, index);
    }



    public WeightVector getEndWeights(int layerIndex,int index){
        return this.get(layerIndex).getEndWeights(index);
    }


    //InputNeuron methods


    public double getInput(int layerIndex,int index){
        return this.get(layerIndex).getInput(index);
    }


    public void setInput(int vectorIndex,int index, int input){
        this.get(vectorIndex).setInput(index,input);
    }

    // HiddenNeuron / OutputNeuron methods



    public double getZ(int vectorIndex,int index){
        return this.get(vectorIndex).getZ(index);
    }



    public void setZ(int vectorIndex,int index,double Z){
        this.get(vectorIndex).setZ(index, Z);
    }



    public void setZ(int layerIndex,int index,double Z,boolean activating){
        this.get(layerIndex).setZ(index,Z,activating);
    }



    public void activate(int layerIndex,int index){
        this.get(layerIndex).activate(index);
    }



    public Neuron getNeuron(int layerIndex,int index){
        return this.get(layerIndex).getNeuron(index);
    }



    public void setBias(int layerIndex,int index, double bias){
        this.get(layerIndex).setBias(index,bias);
    }



    public double getBias(int layerIndex,int index){
        return this.get(layerIndex).getBias(index);
    }



    public void setWeightedSums(NeuronVector prevNeurons,int layerIndex){
        this.get(layerIndex).setWeightedSums(prevNeurons);
    }
}
