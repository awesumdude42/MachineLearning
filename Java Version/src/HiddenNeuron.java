import util.Activation;
import util.Activator;

public class HiddenNeuron extends Neuron{

    public double Z;
    public double A;

    /**
     * Hidden Neuron constructor, a child of the {@code Neuron} class
     * This class introduces Z, the unactivated value of the weighted sum from
     * {@code endWeights}. It also introduces A, the activated value of Z
     * @param start the WeightVector of the weights going out of the Neuron
     * @param end the WeightVector of the weights coming into the Neuron
     */
    public HiddenNeuron(WeightVector start, WeightVector end) {
        super(start, end);
        this.Z = Math.random();
    }

    /**
     * @return the Z value of the Neuron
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
     * @param activating a boolean value denoting whether the Neuron should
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
        this.A = Activation.activate(this.Z);
    }

}
