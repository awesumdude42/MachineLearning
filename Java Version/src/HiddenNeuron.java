import util.Activation;
import util.Activator;

public class HiddenNeuron extends Neuron{

    public double Z;
    public double A;
    public HiddenNeuron(WeightVector start, WeightVector end) {
        super(start, end);
        this.Z = Math.random();
    }

    public double getZ(){
        return this.Z;
    }

    public void setZ(double Z){
        this.Z = Z;

        activate();
    }

    public void setZ(double Z,boolean activating){
        this.Z = Z;

        if(activating) activate();
    }

    public void activate(){
        this.A = Activation.activate(this.Z);
    }

}
