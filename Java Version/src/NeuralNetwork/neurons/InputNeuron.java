package NeuralNetwork.neurons;

import NeuralNetwork.vector.WeightVector;

public class InputNeuron extends Neuron {

    private double input;

    /**
     * The constructor for the InputNeuron
     * @param start the weightVector going out of the thing
     * @param input the input for the neuron to start with
     */
    public InputNeuron(WeightVector start, double input) {
        super(start, null);
        this.input = input;
    }


    /**
     * An overload for the constructor fo the InputNeuron
     * @param start the start WeightVector of the inputNeuron
     */
    public InputNeuron(WeightVector start) {
        super(start, null);
        this.input = Math.random();
    }


    /**
     * get the input of the neuron
     * @return the input of the neuron
     */
    public double getInput(){
        return this.input;
    }

    /**
     * set new input to the Neuron
     * @param input the input to set the neuron to
     */
    public void setInput(double input){
        this.input = input;
    }
}
