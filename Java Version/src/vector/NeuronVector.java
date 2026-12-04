package vector;

import neurons.Neuron;
import weight.Weight;

public class NeuronVector extends Vector<Neuron>{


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


    public static NeuronVector empty(){
        return new NeuronVector(0);
    }


    public void setStartWeights(int index,WeightVector weights){
        this.get(index).setStartWeights(weights);
    }


    public void setStartWeight(int vectorIndex, Weight weight, int index){
        this.get(vectorIndex).setStartWeight(weight,index);
    }



    public WeightVector getStartWeights(int index){
        return this.get(index).getStartWeights();
    }


    public void setStartMultiplier(int vectorIndex,int index,double multiplier){
        //update reference instead of changing the reference the weight refers to
        this.get(vectorIndex).getStartWeights().get(index).setMultiplier(multiplier);
    }


    public void setEndWeights(int index,WeightVector weights){
        this.get(index).setStartWeights(weights);
    }

    public void setEndMultiplier(int vectorIndex,int index, double multiplier){
        //update reference instead of changing the reference that the weight refers to
        this.get(vectorIndex).getEndWeights().get(index).setMultiplier(multiplier);
    }


    public void setEndWeight(int vectorIndex, Weight weight, int index){
        this.get(vectorIndex).setEndWeight(weight,index);
    }


    public WeightVector getEndWeights(int index){
        return this.get(index).getEndWeights();
    }
}
