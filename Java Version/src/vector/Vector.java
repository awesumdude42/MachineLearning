package vector;

import java.util.ArrayList;
import java.util.List;

public class Vector<T> {

    List<T> vector;


    /**
     * Constructor for Vector. Specify the initial length, and the
     * initial list. There doesn't need to be a full list according to
     * the length. All not given values are initialized to null to be reset later
     * @param length the initial length of the Vector
     * @param objects a list of the values passed initially
     */
    public Vector(int length, T... objects){

        vector = new ArrayList<>(length);

        for(int i = 0; i < length; i++){
            if(i > objects.length - 1){
                vector.add(null);
            }else{
                vector.add(objects[i]);
            }
        }
    }


    /**
     * Creates an empty Vector that is able to be added onto with {@code add()}
     * @return the Vector with a length of 0
     * @param <O> the object the vector is of
     */
    public static <O> Vector<O> empty(){
        return new Vector<O>(0);
    }



    /**
     * @param index the index of the index to access
     * @return the Objrct at the index of the Vector
     */
    public T get(int index){
        return vector.get(index);
    }

    /**
     * @return the Vector of the Object
     */
    public Vector<T> getVector(){
        return this;
    }

    /**
     * @return the List of the Object
     */
    public List<T> getList(){
        return vector;
    }

    /**
     * @param object the Object to add
     */
    public void add(T object){
        vector.add(object);
    }

    /**
     * @param index the index to access
     * @param value the new Object to set the value at {@code index} to
     */
    public void set(int index,T value){
        vector.set(index,value);
    }

    /**
     * @return the length of the vector
     */
    public int length(){
        return vector.size();
    }

    /**
     * @return whether the vector is empty or not
     */
    public boolean isEmpty(){
        return vector.isEmpty();
    }
}
