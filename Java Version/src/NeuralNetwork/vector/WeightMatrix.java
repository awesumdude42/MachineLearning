package NeuralNetwork.vector;

import util.Vector;

public class WeightMatrix extends Vector<WeightVector> {
    /**
     * Constructor for WeightMatrix. Specify the initial length, and the
     * initial list. There doesn't need to be a full list according to
     * the length. All not given values are initialized to null to be reset later
     *
     * @param length  the initial length of the Matrix
     * @param objects a list of the WeightVectors passed initially
     */
    public WeightMatrix(int length, WeightVector... objects) {
        super(length, objects);
    }

    public static WeightMatrix empty(){
        return new WeightMatrix(0);
    }

    /**
     * @param vectorIndex the index of the WeightVector in the Matrix
     * @param index the index of the Weight to modify
     * @param multiplier the new multiplier to set
     */
    public void setMultiplier(int vectorIndex,int index,double multiplier) {
        this.get(vectorIndex).get(index).setMultiplier(multiplier);
    }

    /**
     * @param vectorIndex the index of the WeightVector in the Matrix
     * @param index the index of the Weight to access
     * @return the multiplier of accessed Weight
     */
    public double getMultiplier(int vectorIndex,int index){
        return this.get(vectorIndex).get(index).getMultiplier();
    }


    /**
     * @param vectorIndex the index of the WeightVector in the Matrix
     * @param index the index of the Weight to access
     * @return the start index of the accessed Weight
     */
    public int getStart(int vectorIndex, int index){
        return this.get(vectorIndex).get(index).getStart();
    }

    /**
     * @param vectorIndex the index of the WeightVector in the Matrix
     * @param index the index of the Weight to access
     * @return the end index of the accessed Weight
     */
    public int getEnd(int vectorIndex,int index){
        return this.get(vectorIndex).get(index).getEnd();
    }
}
