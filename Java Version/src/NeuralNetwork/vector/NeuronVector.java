package NeuralNetwork.vector;

import NeuralNetwork.neurons.Neuron;
import NeuralNetwork.weight.Weight;
import util.Vector;

public class NeuronVector extends Vector<Neuron> {


    /**
     * Constructor for Vector. Specify the initial length, and the
     * initial list. There doesn't need to be a full list according to
     * the length. All not given values are initialized to null to be reset later
     *
     * @param length  the initial length of the Vector
     * @param objects a list of the values passed initially
     */
    public NeuronVector(int length, Neuron... objects) {
        super(length, objects);
    }


    /**
     * @return an empty array with the length of 0 to add to
     */
    public static NeuronVector empty(){
        return new NeuronVector(0);
    }

    /**
     * makes a Vector with a predefined length, to set an index instead of adding
     * @param length the length of the empty array
     * @return a Vector with a length of {@code length}
     */
    public static NeuronVector empty(int length){
        return new NeuronVector(length);
    }


    /**
     * @param index the index of the Neuron to modify
     * @param weights the new weights to set
     */
    public void setStartWeights(int index,WeightVector weights){
        this.get(index).setStartWeights(weights);
    }

    /**
     * set a certain weight in a Neuron's startWeights Vector
     * @param vectorIndex the index of the neuron in it's vector
     * @param weight the new weight
     * @param index the index of that weight
     */
    public void setStartWeight(int vectorIndex, Weight weight, int index){
        this.get(vectorIndex).setStartWeight(weight,index);
    }


    /**
     * @param index the index of the Neuron to access
     * @return the startWeights WeightVector of a certain
     */
    public WeightVector getStartWeights(int index){
        return this.get(index).getStartWeights();
    }


    /**
     * set the multiplier of a certain weight, keeps the right reference
     * @param vectorIndex the index of the Neuron to modify
     * @param index the index of the weight to modify
     * @param multiplier the new multiplier to set
     */
    public void setStartMultiplier(int vectorIndex,int index,double multiplier){
        //update reference instead of changing the reference the weight refers to
        this.get(vectorIndex).getStartWeights().get(index).setMultiplier(multiplier);
    }


    /**
     * @param index the index of the Neuron to access
     * @param weights the new WeightVector to set the endweights to
     */
    public void setEndWeights(int index,WeightVector weights){
        this.get(index).setStartWeights(weights);
    }

    /**
     * set the end multiplier to retain the correct object reference
     * @param vectorIndex the index of the Neuron in its Vector
     * @param index the index of the weight in its Vector
     * @param multiplier the new multiplier to set
     */
    public void setEndMultiplier(int vectorIndex,int index, double multiplier){
        //update reference instead of changing the reference that the weight refers to
        this.get(vectorIndex).getEndWeights().get(index).setMultiplier(multiplier);
    }


    /**
     * @param vectorIndex the index of the Neuron in its Vector
     * @param weight the new Weight to set
     * @param index the index of the weight
     */
    public void setEndWeight(int vectorIndex, Weight weight, int index){
        this.get(vectorIndex).setEndWeight(weight,index);
    }


    /**
     * get the endweights of a neuron
     * @param index the index of the Neuron to access
     * @return the WeightVector of the neuron's endWeights
     */
    public WeightVector getEndWeights(int index){
        return this.get(index).getEndWeights();
    }
}
