package DecisionTree;

public class Field {
    private String name;
    private double value;

    public Field(String name, double value){
        this.name = name;
        this.value = value;
    }
    public Field(double value){
        this.name = null;
        this.value = value;
    }

    public double getValue(){
        return this.value;
    }

    public String getName(){

        if(this.name == null)
            throw new IllegalCallerException(
                    "Please make sure that the name of the accessed Field is no passed in the constructor"
            );

        return this.name;
    }
}
