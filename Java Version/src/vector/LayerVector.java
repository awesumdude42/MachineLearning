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


    /**
     * @return an empty list
     */
    public static LayerVector empty(){
        return new LayerVector(0);
    }



    //default NeuronVector methods


    /**
     * set the start weights of a Neuron in the layer
     * @param layerIndex the index of the layer to modify
     * @param index the index of the neuron to modify
     * @param weights a WeightVector to set the weights to
     */
    public void setStartWeights(int layerIndex, int index,WeightVector weights){
        this.get(layerIndex).setStartWeights(index,weights);
    }

    /**
     * set a certain start weight in a Neuron
     * @param layerIndex the index of the layer
     * @param vectorIndex the index of the neuron
     * @param weight the Weight object to set the weight to
     * @param index the index of the Weight in its WeightVector
     */
    public void setStartWeight(int layerIndex,int vectorIndex, Weight weight, int index){
        this.get(layerIndex).setStartWeight(vectorIndex,weight,index);
    }


    /**
     * get the start weights of a certain neuron
     * @param layerIndex the index of the layer
     * @param index the index of the neuron that has the startWeight
     * @return the startWeight of accessed neuron
     */
    public WeightVector getStartWeights(int layerIndex,int index){
        return this.get(layerIndex).getStartWeights(index);
    }


    /**
     * set a multiplier in a startweight
     * @param layerIndex the index of the layer
     * @param vectorIndex the index of the neuron
     * @param index the index of the weight in the startWeight WeightVector
     * @param multiplier the multiplier to set the startWeight to
     */
    public void setStartMultiplier(int layerIndex,  int vectorIndex,int index,double multiplier){
        this.get(layerIndex).setStartMultiplier(vectorIndex,index,multiplier);
    }


    /**
     * set the end weights of a Neuron in the layer
     * @param layerIndex the index of the layer to modify
     * @param index the index of the neuron to modify
     * @param weights a WeightVector to set the weights to
     */
    public void setEndWeights(int layerIndex, int index,WeightVector weights){
        this.get(layerIndex).setEndWeights(index,weights);
    }

    /**
     * set a multiplier in a endweight
     * @param layerIndex the index of the layer
     * @param vectorIndex the index of the neuron
     * @param index the index of the weight in the endWeight WeightVector
     * @param multiplier the multiplier to set the endWeight to
     */
    public void setEndMultiplier(int layerIndex,int vectorIndex,int index, double multiplier){
        this.get(layerIndex).setEndMultiplier(vectorIndex,index,multiplier);
    }


    /**
     * set a certain end weight in a Neuron
     * @param layerIndex the index of the layer
     * @param vectorIndex the index of the neuron
     * @param weight the Weight object to set the weight to
     * @param index the index of the Weight in its WeightVector
     */
    public void setEndWeight(int layerIndex,int vectorIndex, Weight weight, int index){
        this.get(layerIndex).setEndWeight(vectorIndex, weight, index);
    }


    /**
     * get the end weights of a certain neuron
     * @param layerIndex the index of the layer
     * @param index the index of the neuron that has the endWeight
     * @return the endWeight of accessed neuron
     */
    public WeightVector getEndWeights(int layerIndex,int index){
        return this.get(layerIndex).getEndWeights(index);
    }


    //InputNeuron methods


    /**
     * gets the input of a neuron
     * @param layerIndex the index of the neuron
     * @param index the index of the neuron
     * @return
     */
    public double getInput(int layerIndex,int index){
        return this.get(layerIndex).getInput(index);
    }


    /**
     * set the inputs of the neuron
     * @param layerIndex the index of the layer
     * @param index the index of the neuron
     * @param input the new input to set
     */
    public void setInput(int layerIndex,int index, int input){
        this.get(layerIndex).setInput(index,input);
    }

    // HiddenNeuron / OutputNeuron methods


    /**
     * get the Z value
     * @param layerIndex the index of the layer
     * @param index the index of the Neuron
     * @return the Z value of the Neuron
     */
    public double getZ(int layerIndex,int index){
        return this.get(layerIndex).getZ(index);
    }


    /**
     * set the Z of a certain neuron
     * @param layerIndex the index of the layer
     * @param index the index of the neuron
     * @param Z the new Z value
     */
    public void setZ(int layerIndex,int index,double Z){
        this.get(layerIndex).setZ(index, Z);
    }


    /**
     * set the Z but with the activating boolean
     * @param layerIndex layer index of the neuron
     * @param index the index of the neuron
     * @param Z the new Z
     * @param activating whether or not to activate
     */
    public void setZ(int layerIndex,int index,double Z,boolean activating){
        this.get(layerIndex).setZ(index,Z,activating);
    }


    /**
     * activate a neuron
     * @param layerIndex the index of the neuron's layer
     * @param index the index of the neurons layer
     */
    public void activate(int layerIndex,int index){
        this.get(layerIndex).activate(index);
    }


    /**
     * get a neuron
     * @param layerIndex index of a layer
     * @param index index of the neuron to get
     * @return
     */
    public Neuron getNeuron(int layerIndex,int index){
        return this.get(layerIndex).getNeuron(index);
    }


    /**
     * set the bias of a neuron during training
     * @param layerIndex the index of the neuron in its layer
     * @param index the index of the neuron
     * @param bias the new bias to set
     */
    public void setBias(int layerIndex,int index, double bias){
        this.get(layerIndex).setBias(index,bias);
    }


    /**
     * gets the bias of a neuron
     * @param layerIndex the index of a neuron's layer
     * @param index the index of the neuron in the layer
     * @return the neuron's bias
     */
    public double getBias(int layerIndex,int index){
        return this.get(layerIndex).getBias(index);
    }


    /**
     * calculates the weighted sum of a layer
     * @param prevNeurons the previous layer's neurons
     * @param layerIndex the index of the current layer
     */
    public void setWeightedSums(NeuronVector prevNeurons,int layerIndex){
        this.get(layerIndex).setWeightedSums(prevNeurons);
    }
}
