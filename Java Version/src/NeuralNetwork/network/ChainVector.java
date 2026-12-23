package NeuralNetwork.network;

import NeuralNetwork.vector.LayerVector;

import java.util.ArrayList;
import java.util.List;

public class ChainVector {
    //This is a vector, but will not extend the Vector class,
    //this is a completely custom object build for one thing

    List<List<List<Double>>> chain;

    public ChainVector(LayerVector vector) {
        //this should create the thing

        //loop through each Layer

        chain = new ArrayList<>(vector.length());
        for (int i = 0; i < vector.length(); i++) {
            //loop through the vectors
            //now, we need to add the next dimension

            chain.set(i, new ArrayList<>(vector.get(i).getNeurons().length()));

            //loop through the neurons

            for (int j = 0; j < vector.get(i).getNeurons().length(); j++) {
                // init the third dimension
                chain.get(i).set(j, new ArrayList<>(vector.get(i).getNeuron(j).getEndWeights().length()));
            }
        }
    }


    public void setV(int layerIndex, int neuronIndex,int weightIndex, double V){
        //layers are indexed backwards, so we need to reverse it
        int chainLayerIndex = chain.size() - layerIndex;

        chain.get(chainLayerIndex).get(neuronIndex).set(weightIndex,V);
    }

    public double getV(int layerIndex, int neuronIndex,int weightIndex){
        int chainLayerIndex = chain.size() - layerIndex;

        return chain.get(chainLayerIndex).get(neuronIndex).get(weightIndex);
    }
}
