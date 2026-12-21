package neurons;

import layer.LayerType;

public class BackpropNeuron {
    private double[] weight; // endWeight
    private double bias;
    private int neuronIndex;
    private int layerIndex;


    /**
     * overloaded constructor of the BackpropNeuron, used for hidden neurons
     * @param neuronIndex index of the neuron in its layer
     * @param layerIndex index of the neuron's layer in the network.
     * @param weight the weight of the neuron
     * @param bias the bias of the neuron
     */
    public BackpropNeuron(int neuronIndex, int layerIndex, double[] weight, double bias) {
        this.layerIndex = layerIndex;
        this.neuronIndex = neuronIndex;
        this.weight = weight;
        this.bias = bias;
    }




    /**
     * gets the weight of the neuron
     * @return the weight of the neuron
     */
    public double[] getWeights(){
        return this.weight;
    }

    /**
     * gets the bias of the neuron
     * @return the bias of the neuron
     */
    public double getBias(){
        return this.bias;
    }

    /**
     * gets the index of the neuron's layer in the network
     * @return the layerIndex of the neuron
     */
    public int getLayerIndex(){
        return this.layerIndex;
    }

    /**
     * gets the index of the neuron's layer in the network
     * @return the layerIndex of the neuron
     */
    public int getNeuronIndex(){
        return this.neuronIndex;
    }

}
