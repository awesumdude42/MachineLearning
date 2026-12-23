package NeuralNetwork.neurons;

import NeuralNetwork.vector.WeightVector;
import NeuralNetwork.weight.Weight;

public class Neuron {

    private WeightVector startWeights;
    private WeightVector endWeights;

    /**
     * Constructor for neurons.Neuron
     * @param start the weights going out of the neurons.Neuron
     * @param end the weights coming into the neurons.Neuron
     */
    public Neuron(WeightVector start, WeightVector end){
        this.startWeights = start;
        this.endWeights = end;
    }



    /**
     * @param weights the new WeightVector to set the weights to
     */
    public void setStartWeights(WeightVector weights){
        this.startWeights = weights;
    }

    /**
     * @param weight the new Weight to set the value to
     * @param index the index of the Weight to access
     */
    public void setStartWeight(Weight weight, int index){
        startWeights.set(index,weight);
    }


    /**
     * @return the startWeights WeightVector
     */
    public WeightVector getStartWeights(){
        return startWeights;
    }

    /**
     * @param index the index of the startWeights to access
     * @param multiplier the new multiplier to set
     */
    public void setStartMultiplier(int index,double multiplier){
        //update reference instead of changing the reference the weight refers to
        startWeights.get(index).setMultiplier(multiplier);
    }

    /**
     * @param weights the WeightVector to set the endWeights to
     */
    public void setEndWeights(WeightVector weights){
        this.endWeights = weights;
    }

    /**
     * @param index the index of the endWeights to access
     * @param multiplier the new multiplier to set
     */
    public void setEndMultiplier(int index, double multiplier){
        //update reference instead of changing the reference that the weight refers to
        endWeights.get(index).setMultiplier(multiplier);
    }

    /**
     * @param weight the new Weight to set the value to
     * @param index the index of the Weight to accesss
     */
    public void setEndWeight(Weight weight, int index){
        endWeights.set(index,weight);
    }

    /**
     * @return the endWeights WeightVector
     */
    public WeightVector getEndWeights(){
        return endWeights;
    }

    /**
     * @return the neurons
     */
    public Neuron get(){
        return this;
    }
}
