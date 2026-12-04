package weight;

public class Weight {

    private int startIndex;
    private int endIndex;
    private double multiplier;


    /**
     * The constructor for the Weight
     * @param startIndex the index that the weight starts at
     * @param endIndex the index that the weight ends at
     * @param multiplier the multiplier of the4 weight
     */
    public Weight(int startIndex,int endIndex, double multiplier){
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.multiplier = multiplier;
    }


    /**
     * @param multiplier the new multiplier to set the multiplier to
     */
    public void setMultiplier(double multiplier) {
        this.multiplier = multiplier;
    }

    /**
     * @return the current multiplier of the Weight
     */
    public double getMultiplier(){
        return this.multiplier;
    }

    /**
     * @return the start index of the Weight
     */
    public int getStart(){
        return this.startIndex;
    }

    /**
     * @return the end index of the Weight
     */
    public int getEnd(){

        return this.endIndex;



    }

}
