package NeuralNetwork.neurons;

import NeuralNetwork.activation.Activation;
import NeuralNetwork.activation.Activator;
import NeuralNetwork.vector.WeightVector;

public class HiddenNeuron extends Neuron {

    public double Z;
    public double A;
    private Activator activationMethod;

    private double bias;

    /**
     * Hidden neurons.Neuron constructor, a child of the {@code neurons.Neuron} class
     * This class introduces Z, the unactivated value of the weighted sum from
     * {@code endWeights}. It also introduces A, the activated value of Z
     * @param start the WeightVector of the weights going out of the neurons.Neuron
     * @param end the WeightVector of the weights coming into the neurons.Neuron
     */
    public HiddenNeuron(WeightVector start, WeightVector end) {
        super(start, end);
        activationMethod = Activator.RELU;
        this.Z = Math.random();

        bias = Math.random();
    }

    /**
     * @return the Z value of the neurons.Neuron
     */
    public double getZ(){
        return this.Z;
    }

    /**
     * An overload of the setZ method that sets the Z value and
     * reactivates A.
     * @param Z the new Z value
     */
    public void setZ(double Z){
        this.Z = Z;

        activate();
    }

    /**
     * An overload of the setZ method that sets the Z value and
     * only reactivates A if true is passed into the Parameters
     * @param Z the new Z value
     * @param activating a boolean value denoting whether the neurons.Neuron should
     * reactivate
     */
    public void setZ(double Z,boolean activating){
        this.Z = Z;

        if(activating) activate();
    }

    /**
     * A void method that activates the A value using the activation method
     * from the Activation class
     */
    public void activate(){
        this.A = Activation.activate(this.Z,this.activationMethod);
    }


    /**
     * @return the bias of the neuron
     */
    public double getBias(){
        return this.bias;
    }


    /**
     * @param bias the new bias to set
     */
    public void setBias(double bias){
        this.bias = bias;
    }


    public double getA(){
        return this.A;
    }

    public void setA(double A){
        this.A = A;
    }

    public void setActivationMethod(Activator activationMethod){
        this.activationMethod = activationMethod;
    }

    public Activator getActivationMethod(){
        return this.activationMethod;
    }

}
