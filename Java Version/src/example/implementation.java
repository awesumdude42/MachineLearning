package example;

import layer.Layer;
import network.DescentMethod;
import network.TrainingNeuralNetwork;
import neurons.Neuron;
import vector.WeightVector;

/**
 * @author awesumdude42
 */
public class implementation {


    public static void main(String[] args) {
        //This is an example of how to use the library when it is fully done
        //everything is subject to change

        //neurons in first layer(input): 6
        //neurons in second layer(hidden):13
        //neurons in third layer(hidden):13
        //neurons in fourth layer(hidden):13
        //neurons in last layer(output):2
        TrainingNeuralNetwork network = new TrainingNeuralNetwork( 6, 13, 13, 13, 2);

        //feed values into the network, dummy values
        network.calculate(1, 2, 3, 4, 5,6);

        network.setMethod(DescentMethod.STOCHASTIC);

        // training loop
        // set minimum for cost to reach or check if it reached has reached its local minima
        //currently, this will loop infinitely because the methods are not properly implemented, the 100000 queries will work though
        while (network.getCost() > 0.4 && !network.reachedMinima()) {
            //recalculate ith different values from dataset, using hardcoded dummy values as a
            network.calculate(16, 5, 113, 231, 1, 2);
            network.setExpectedResults(0,0); // set the actual training classification of this run in the dataset,
            // 2 parameters for the amount of output neurons
            network.adjust(); // adjust the weights according to the training algorithm(stochastic gradient descent with backpropagation in this case)

            //add 1 to the queries
            network.addQueries(1);
            // set a point where the network should have finished training, to prevent an infinite loop if it doesn't
            // reach the cost goal
            if (network.getQueries() > 100000) {
                break;
            }
        }

        //utility functions
        int index = 0; // index of layer to access
        Layer layer = network.get(index);

        Neuron neuron = layer.getNeuron(0); // returns the starting neuron in the vector of the Layer
        //Not everything is implemented but it enough to compile, currently will not train
        WeightVector weights = neuron.getEndWeights();
    }

}
