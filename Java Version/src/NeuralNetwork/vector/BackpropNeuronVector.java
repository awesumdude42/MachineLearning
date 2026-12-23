package NeuralNetwork.vector;

import NeuralNetwork.neurons.BackpropNeuron;
import util.Vector;

public class BackpropNeuronVector extends Vector<BackpropNeuron> {
    /**
     * Constructor for Vector. Specify the initial length, and the
     * initial list. There doesn't need to be a full list according to
     * the length. All not given values are initialized to null to be reset later
     *
     * @param length  the initial length of the Vector
     * @param objects a list of the values passed initially
     */
    public BackpropNeuronVector(int length, BackpropNeuron... objects) {
        super(length, objects);
    }

    /**
     * @return a BackpropNeuronVector with size 0
     */
    public static BackpropNeuronVector empty(){
        return new BackpropNeuronVector(0);
    }


    /**
     * @param index the index of the neuron to access
     * @return the weight of the accessed neuron
     */
    public double[] getWeights(int index){
        return this.get(index).getWeights();
    }


    /**
     * @param index the index of the neuron to access
     * @return the bias of the accessed neuron
     */
    public double getBias(int index){
        return this.get(index).getBias();
    }


    /**
     * @param index the index of the neuron to access
     * @return the layerIndex of the accessed neuron
     */
    public int getLayerIndex(int index){
        return this.get(index).getLayerIndex();
    }

    /**
     * @param index the index of the neuron to access
     * @return the neuronIndex of the accessed neuron
     */

    public int getNeuronIndex(int index){
        return this.get(index).getNeuronIndex();
    }
}
