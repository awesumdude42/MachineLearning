package NeuralNetwork.vector;

import util.Vector;

public class BackpropNeuronMatrix extends Vector<BackpropNeuronVector> {
    /**
     * Constructor for Matrix. Specify the initial length, and the
     * initial list. There doesn't need to be a full list according to
     * the length. All not given values are initialized to null to be reset later
     *
     * @param length  the initial length of the Matrix
     * @param objects a list of the values passed initially
     */
    public BackpropNeuronMatrix(int length, BackpropNeuronVector... objects) {
        super(length, objects);
    }

    public static BackpropNeuronMatrix empty(){
        return new BackpropNeuronMatrix(0);
    }


    /**
     * @param neuronIndex the index of the neuron in the layer
     * @param layerIndex the index of the layer
     * @return the weight of the accessed neuron
     */
    public double[] getWeights(int neuronIndex,int layerIndex){
        return this.get(layerIndex).getWeights(neuronIndex);
    }


    /**
     * @param neuronIndex the index of the neuron in the layer
     * @param layerIndex the index of the layer
     * @return the bias of the accessed neuron
     */
    public double getBias(int neuronIndex,int layerIndex){
        return this.get(layerIndex).getBias(neuronIndex);
    }



    /**
     * @param neuronIndex the index of the neuron in the layer
     * @param layerIndex the index of the layer
     * @return the layerIndex of the accessed neuron
     */
    public int getLayerIndex(int neuronIndex,int layerIndex){
        return this.get(layerIndex).getLayerIndex(neuronIndex);
    }



    /**
     * @param neuronIndex the index of the neuron in the layer
     * @param layerIndex the index of the layer
     * @return the neuronIndex of the accessed neuron
     */
    public int getNeuronIndex(int neuronIndex,int layerIndex){
        return this.get(layerIndex).getNeuronIndex(neuronIndex);
    }
}
