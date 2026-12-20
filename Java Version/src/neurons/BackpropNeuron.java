package neurons;

import layer.LayerType;

public class BackpropNeuron {
    private double weight; // endWeight
    private double bias;
    private LayerType type;
    private int neuronIndex;
    private int layerIndex;


    /**
     * overloaded constructor of the BackpropNeuron, used for hidden neurons
     * @param neuronIndex index of the neuron in its layer
     * @param layerIndex index of the neuron's layer in the network.
     * @param weight the weight of the neuron
     * @param bias the bias of the neuron
     */
    public BackpropNeuron(int neuronIndex, int layerIndex, double weight, double bias) {
        this.type = LayerType.HIDDEN;
        this.layerIndex = layerIndex;
        this.neuronIndex = neuronIndex;
        this.weight = weight;
        this.bias = bias;
    }

    /**
     * overloaded constructor of the BackpropNeuron, used for Output layers
     * @param neuronIndex the index of the neuron in its layer
     * @param layerIndex the index of the neuron's layer in the network
     * @param value the value of the neuron. Either a weight or bias based on the type of the neuron vector
     */
    public BackpropNeuron(int neuronIndex, int layerIndex, double value){
        this.type = LayerType.OUTPUT;

        this.layerIndex = layerIndex;
        this.neuronIndex = neuronIndex;
    }


    /**
     * gets the weight of the neuron
     * @return the weight of the neuron
     */
    public double getWeight(){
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


    /**
     * @return the type of the neuron
     */
    public LayerType getType(){
        return this.type;
    }
}
