//package example;
//
//import layer.Layer;
//import neurons.Neuron;
//
///**
// * @author awesumdude42
// */
//public class implementation {
//
//
//    public static void main(String[] args) {
//        //This is an example of how to use the library when it is fully done
//        //everything is subject to change
//
//        //specify the amount of layers:5
//        //neurons in first layer(input): 6
//        //neurons in second layer(hidden):13
//        //neurons in third layer(hidden):13
//        //neurons in fourth layer(hidden):13
//        //neurons in last layer(output):2
//        NeuralNetwork network = new NeuralNetwork(5, 6, 13, 13, 13, 2);
//
//        //feed values into the network, dummy values
//        network.calculate(1, 2, 3, 4, 5, 6);
//
//        while (network.getCost() > 0.4) {// set minimum for cost to reach
//            //recalculate ith different values from dataset, using hardcoded dummy values as a
//            network.calculate(16, 5, 113, 231, 1, 2);
//
//            network.adjust(); // adjust the weights according to the training algorithm
//
//            //add 1 to the queries
//            network.addQueries(1);
//            // set a point where the network should have finished training, to prevent an infinite loop if it doesn't
//            // reach the cost goal
//            if (network.getQueries > 100000) {
//                break;
//            }
//        }
//
//        //utility functions
//        int index = 0; // index of layer to access
//        Layer layer = network.get(index);
//
//        Neuron neuron = layer.get(0); // returns the starting neuron in the vector of the Layer
//        //implementation of Neurons can be found in the source code, the NeuralNetwork class and Layer classes still need
//        // to be implemented
//    }
//
//}
