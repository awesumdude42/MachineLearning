public class Neuron {

    private WeightVector startWeights;
    private WeightVector endWeights;

    public Neuron(WeightVector start, WeightVector end){
        this.startWeights = start;
        this.endWeights = end;
    }

    public void setStartWeights(WeightVector weights){
        this.startWeights = weights;
    }

    public void setStartMultiplier(int index,double multiplier){
        //update reference instead of changing the reference the weight refers to
        startWeights.get(index).setMultiplier(multiplier);
    }

    public void setEndWeights(WeightVector weights){
        this.endWeights = weights;
    }

    public void setEndMultiplier(int index, double multiplier){
        //update reference instead of changing the reference that the weight refers to
        endWeights.get(index).setMultiplier(multiplier);
    }
}
