package example;

import activation.Activator;
import layer.Layer;
import network.Output;
import network.TrainingNeuralNetwork;
import neurons.Neuron;
import vector.WeightVector;

import java.util.function.BooleanSupplier;

/**
 * @author awesumdude42
 */
public class implementation {


    public static void main(String[] args) {
        /*Here is an example of how someone would go about using the library

        first, decide how the training will work
        there are two different methods to train the model:
        Stochastic Gradient Descent and Batch-Based Gradient Descent

        The goal of a neural network is to solve for a complex nonlinear function.

        It does this with a special cost function that dictates how far away the actual output
        is from the expected output. The higher the output, the worse the network performed.

        The process of "Gradient Descent" is adjusting the weights and bias components of the
        network in order to minimize the cost


        So, what does Stochastic and Batch Based mean? Essentially, it is how many training examples the
        training process takes into consideration when adjusting the values.

        Stochastic adjusts the values based on every training example.


        Batch-Based, as the name suggests, trains in batches. It collects the values that stochastic would
        adjust immediately and takes the average of all of the values, and adjusts based on that

        What are the pros and cons of each method?

        Stochastic is more volatile and faster because it relies on less training examples,
        but batch based will be more accurate. It does take longer though.
        */



        //Create the neural network, define the number of neurons in each layer

        //Input Layer: 5 neurons
        //Hidden Layer 1: 7 neurons
        //Hidden Layer 2: 2 neurons
        //Output Layer: 3 neurons
        //weights and biases initialized randomly
        TrainingNeuralNetwork network = new TrainingNeuralNetwork(5,7,2,3);

        //set activation method

        /*

        What is an activation? Essentially, a neural network is just a bunch of sums.
        The equation for a neuron is output = input * weightMultiplier + bias,
        and that output gets passed into the next neuron
        This is exactly a linear equation y = mx + b

        It wouldn't be able to solve for nonlinear functions without introducing change
        to the outputs of the neurons. It does this by putting the output into an activation
        function that lets the network interpret nonlinear functions.
        */
        network.setActivationMethod(Activator.RELU);

        //Stochastic Training Loop
        {
            while (network.reachedMinima() || network.getCost() < 0.5){ // minima method not implemented yet

                //calculate with current weights and biases, length of inputs must be the amount of input neurons
                network.calculate(1,2,3,4,5);// placeholder inputs

                //set the expected results according to user's dataset. Must be the amounts of neurons defined above
                network.setExpectedResults(1,1,2); // placeholder outputs


                /*

                The output is a custom Object

                it contains:
                the results of each neuron,
                the inputs associated with these certain outputs,
                and the index of the favored output in the results vector
                 */

                Output output = network.getOutput();

                network.training(); // runs the gradient descent on current step

                network.addQueries(1);//add a query each loop, because each loop is well, a query

                //you can also get the amount of queries already tried
                int queries = network.getQueries();

                network.adjust(); // adjust the values based on stochastic gradient descent step


                //if the amount of queries exceeds a certain amount,
                // the network took too long
                if(queries > 1000000) break;

            }
        }

        //Batch Based Gradient Descent
        {
            //loop through a certain amount of batches
            for(int i = 0; i < 10000; i++ ) {//placeholder

                int batchIndex = i % 100; // cycling through 100 batches over and over
                /* code to get the batch from dataset here*/

                {//you would loop through the training examples in the batch



                    //basically the same stuff as the stochastic stuff

                    network.calculate(1,2,3,4,5);
                    network.setExpectedResults(1,1,2);
                    Output output = network.getOutput();
                    network.training();
                    network.addQueries(1);
                    int queries = network.getQueries();

                    //now, you have the option of getting the cost
                    // or output at certain indices, because, the network keeps track
                    // of the outputs and costs of every single training example in the batch
                    double cost = network.getCost(0);
                    Output outputAt7 = network.getOutput(7);
                }
                //after all of the training examples in the batch, then, you would call adjust();

                /*
                this clears all "cached" outputs and costs. Because it saves these costs and output,
                the network is able to figure out that it should perform batch based gradient descent and not
                stochastic gradient descent
                 */
                network.adjust();


            }
        }
    }

}
