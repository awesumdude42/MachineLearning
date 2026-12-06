package network;

public class Output {

    private int index;
    private double[] results;

    public Output(int index, double... results){
        this.index = index;
        this.results = results;
    }

    public int getIndex(){
        return index;
    }

    public double[] getResults(){
        return results;
    }
}
