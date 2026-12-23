package NeuralNetwork.network;

import util.Vector;

public class OutputVector extends Vector<Output> {
    /**
     * Constructor for Vector. Specify the initial length, and the
     * initial list. There doesn't need to be a full list according to
     * the length. All not given values are initialized to null to be reset later
     *
     * @param length  the initial length of the Vector
     * @param objects a list of the values passed initially
     */
    public OutputVector(int length, Output... objects) {
        super(length, objects);
    }

    public static OutputVector empty(){
        return new OutputVector(0);
    }
    public int getIndex(int index){
        return this.get(index).getIndex();
    }

    public double[] getResults(int index){
        return this.get(index).getResults();
    }
    public double[] getAssociatedInput(int index){
        return this.get(index).getAssociatedInput();
    }
}
