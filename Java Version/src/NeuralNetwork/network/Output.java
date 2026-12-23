package NeuralNetwork.network;

public class Output {

    private int index;
    private double[] results;
    private double[] associatedInputs;

    public Output(int index, double[] results,double[] associatedInputs){
        this.index = index;
        this.results = results;
        this.associatedInputs = associatedInputs;
    }

    public int getIndex(){
        return index;
    }

    public double[] getResults(){
        return results;
    }
    public double[] getAssociatedInput(){
        return this.associatedInputs;
    }
}
