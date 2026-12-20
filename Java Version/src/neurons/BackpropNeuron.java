package neurons;

import layer.LayerType;

public class BackpropNeuron {
    private double weight;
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
     * overloaded constructor of the BackpropNeuron, used for Input and Output layers
     * @param type the type of the neuron
     * @param neuronIndex the index of the neuron in its layer
     * @param layerIndex the index of the neuron's layer in the network
     * @param value the value of the neuron. Either a weight or bias based on the type of the neuron vector
     */
    public BackpropNeuron(LayerType type, int neuronIndex, int layerIndex, double value){
        switch(type){
            case INPUT ->{
                this.type = LayerType.INPUT;
                this.weight = value;
            }

            case HIDDEN ->
                throw new IllegalArgumentException("Please use the other constructor to init a HiddenNeuron");

            case OUTPUT -> {
                this.type = LayerType.OUTPUT;
                this.bias = value;
            }
        }

        this.layerIndex = layerIndex;
        this.neuronIndex = neuronIndex;
    }


    /**
     * gets the weight of the neuron. Throws exception if the weight isn't able to be accessed
     * @return the weight of the neuron
     */
    public double getWeight(){
        if(type == LayerType.OUTPUT){
            throw new IllegalArgumentException("You cannot get the weight of an output neuron");
        }
        return this.weight;
    }

    /**
     * gets the bias of the neuron. Throws exception if the bias isn't able to be accessed
     * @return the bias of the neuron
     */
    public double getBias(){
        if(type == LayerType.INPUT){
            throw new IllegalArgumentException("You cannot get the bias of an input neuron");
        }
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
