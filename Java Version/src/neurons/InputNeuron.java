package neurons;

import vector.WeightVector;

public class InputNeuron extends Neuron {

    private double input;

    public InputNeuron(WeightVector start, double input) {
        super(start, null);
        this.input = input;
    }


    public double getInput(){
        return this.input;
    }

    public void setInput(int input){
        this.input = input;
    }
}
