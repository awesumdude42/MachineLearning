package NeuralNetwork.vector;

import util.Vector;

public class BackpropNeuron3d extends Vector<BackpropNeuronMatrix> {

    /**
     * Constructor for Vector. Specify the initial length, and the
     * initial list. There doesn't need to be a full list according to
     * the length. All not given values are initialized to null to be reset later
     *
     * @param length  the initial length of the Vector
     * @param objects a list of the values passed initially
     */
    public BackpropNeuron3d(int length, BackpropNeuronMatrix... objects) {
        super(length, objects);
    }


    /**
     * creates an empty BackpropNeuron3d
     * @return a BackpropNeuron3d with a length of 0 to be added on to
     */
    public static BackpropNeuron3d empty(){
        return new BackpropNeuron3d(0);
    }

    /**
     * @param neuronIndex the index of the neuron in the layer
     * @param layerIndex the index of the layer
     * @param networkIndex the index of the neuron in which it resides
     * @return the weight of the accessed neuron
     */
    public double[] getWeights(int networkIndex, int layerIndex,int neuronIndex){
        return this.get(networkIndex).getWeights(neuronIndex,layerIndex);
    }


    /**
     * @param neuronIndex the index of the neuron in the layer
     * @param layerIndex the index of the layer
     * @param networkIndex the index of the network in which it resides
     * @return the bias of the accessed neuron
     */
    public double getBias(int networkIndex, int layerIndex,int neuronIndex){
        return this.get(networkIndex).getBias(neuronIndex,layerIndex);
    }



    /**
     * @param neuronIndex the index of the neuron in the layer
     * @param layerIndex the index of the layer
     * @param networkIndex the index of the network in which it resides
     * @return the layerIndex of the accessed neuron
     */
    public int getLayerIndex(int networkIndex, int layerIndex,int neuronIndex){
        return this.get(networkIndex).getLayerIndex(neuronIndex,layerIndex);
    }



    /**
     * @param neuronIndex the index of the neuron in the layer
     * @param layerIndex the index of the layer
     * @param networkIndex the index of the network in which the neuron resides
     * @return the neuronIndex of the accessed neuron
     */
    public int getNeuronIndex(int networkIndex, int layerIndex,int neuronIndex){
        return this.get(networkIndex).getNeuronIndex(neuronIndex,layerIndex);
    }
}
