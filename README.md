# Welcome to Machine Learning

## What is it?

Hello! Welcome to my project: Machine Learning. 
I have a science fair coming up and I need to learn
neural networks and some other algorithms for that,
so I will be writing it all from scratch so that
I can easily use the classes and code I write here,
in this repo! Basically, my own neural network
library(at least that's the goal!). I will also be
making some other things like decision trees and 
random forests!

## Versions

I will be making 2 versions: Python, and Java. I am more
familiar with java, but I will be writing my science fair
code in Python, so I will first lay out and test in Java,
then make the code in Python so I can use it in my science fair.

## The Plan

I will be having at least the following ML algorithms:
* Neural Networks
  * Basic Version
* Decision Trees
* Random Forest

I will make training files and train each model and see how 
it performs. They should all be configurable. For example,
a neural network must be able to be created with x layers
and users should be able to specify the amount of neurons
in each individual layer.

If time permits, I will try and make a brief visualization
of my neural network class being trained on the MNIST database.

## Implementation Examples

here is an implementation example of the Java version of neural networks. Changes can still be made, but this is the gist of it!

The code will compile, but the training algorithm is not yet finished,
so it will not train properly
```java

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

```

## How to use

Currently only the java version of the neural networks are implemented. Copy the packages(excluding the example package) into a local IDE
to and then create a test file like the one in the example package. Everything has been implemented, but not yet tested,
so running it will not work. The cost function has been implemented, but the backpropagation is not done. it has been
majorly implemented though.

