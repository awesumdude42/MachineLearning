package NeuralNetwork.vector;

import NeuralNetwork.weight.Weight;
import util.Vector;

public class WeightVector extends Vector<Weight> {
    /**
     * Constructor for Vector. Specify the initial length, and the
     * initial list. There doesn't need to be a full list according to
     * the length. All not given values are initialized to null to be reset later
     *
     * @param length  the initial length of the Vector
     * @param objects a list of the values passed initially
     */
    public WeightVector(int length, Weight... objects) {
        super(length, objects);
    }

    public static WeightVector empty(){
        return new WeightVector(0);
    }

    /**
     * @param index the index of the Weight to modify
     * @param multiplier the new multiplier to set
     */
    public void setMultiplier(int index,double multiplier) {
        this.get(index).setMultiplier(multiplier);
    }

    /**
     * @param index the index of the Weight to access
     * @return the multiplier of accessed Weight
     */
    public double getMultiplier(int index){
        return this.get(index).getMultiplier();
    }


    /**
     * @param index the index of the Weight to access
     * @return the start index of the accessed Weight
     */
    public int getStart(int index){
        return this.get(index).getStart();
    }

    /**
     * @param index the index of the Weight to access
     * @return the end index of the accessed Weight
     */
    public int getEnd(int index){
        return this.get(index).getEnd();
    }

}
