package DecisionTree;

import util.Vector;

public class FieldVector extends Vector<Field> {
    /**
     * Constructor for FieldVector. Specify the initial length, and the
     * initial list. There doesn't need to be a full list according to
     * the length. All not given values are initialized to null to be reset later
     *
     * @param length  the initial length of the FieldVector
     * @param objects a list of the values passed initially
     */
    public FieldVector(int length, Field... objects) {
        super(length, objects);
    }


    public static FieldVector empty(){
        return new FieldVector(0);
    }

    public String getName(int index){
        return this.get(index).getName();
    }

    public double getValue(int index){
        return this.get(index).getValue();
    }

    public double getValue(String key){
        return this.get(key).getValue();
    }


    public Field get(String key){
        Field returnValue = null;
        int counter = 0;
        for(int i = 0; i < this.length(); i++){
            if (this.get(i).getName().equals(key)) {
                returnValue = this.get(i);
                counter +=1;
            }
        }

        if(counter > 1){
            throw new IllegalCallerException("You have multiple values of the same key in your FieldVector");
        }

        if(returnValue == null){
            throw new IllegalCallerException("There is no value in the FieldVector with the entered key");
        }else{
            return returnValue;
        }
    }


}
