# Hello! Welcome to the class hierarchy!

This is version 2 of this library. The issue was that it was written with the idea 
in mind that a Vector of weights would be stored according to the starting neuron,
but the weighted sums actually matter for the ending neuron. So, the new class 
hierarchy will be constructed so that a Neuron has a "start weight" which are the
weights leading outwards from the Neuron. Each Neuron will also have a "end weight"
Vector which corresponds to the ones coming inwards from the previous Layer. one 
thing to note about the start and end weights, is that the start weight for one 
neuron will be the end weights of the next layer, so we need the starting and 
ending weight vectors to reference the same value so that the multipliers change


So, let's start with our Weights.
## Weight class

A weight class needs to carry multiple values
* the actual weight
* an index of the starting Neuron of the weight
* an index of the ending Neuron of the weight

The methods of the class should be
* A setter for the weights multiplier, this should change all of the weights 
because they reference the same value
* A getter for the multiplier
* a getter for the start index
* a getter for the end index


Next, we need to figure out a way to store the values
I want to create a Vector class that I am able to extend in different 
c lasses to create specialized Vector classes

## Vector<T>

a vector only has one instance variable:
* vector, an arraylist of type T that stores the vector

The vector class constructor will take a length and array of T to create the 
arraylist In children classes, there will be overloaded constructors for 
extra customizability

The methods of the Vector class will be the regular arraylist methods so that
the children classes can inherit it

## WeightVector extends Vector<Weight>

A class to handle vectors of weights!

The methods of this class will be the same getter and setter
methods of the Weight
class, except with an index parameter to access the specific weight

## Neuron

The neuron has A LOT of instance variables

* startWeights, a WeightVector for the weights going out of the Neuron
* endWeights, a WeightVector for the weights going into the Neuron

Methods:
* getters and setters of each instance variables

## Hidden Neuron extend Neuron

instance variables added:
* Z - unactivated value of weighted sum
* A - activated value of weighted sum

## OutputNeuron extends Neuron

A Neuron with a constructor that sets the endWeights to null

instance variables added:
Input value

## OutputNeuron extends HiddenNeuron

A HiddenNeuron with a constructor that sets the startWeights to null

## WeightMatrix extends Vector<WeightVector>

WeightMatrix is a Vector of Vectors! We will need it for weighted sums and matrix * Vector multiplication

its methods will be the same as WeightVector, but factoring in the column index

## NeuronVector extends Vector<Neuron>

Vector for Neurons

methods will be the same as regular Neurons

## enum LayerType
consists of 3 values in order to initialize Neurons correctly depending on the Neuron

* Input
* Hidden
* Output

## Layer

Layer will be the second highest thing! it will have a few things. 

instance variables:
* startWeights, a WeightMatrix that consists of the every Neuron's start weights
* endWeights, the same gist for endWeights
* a NeuronVector of every neuron in the Layer
* a LayerType dictating how to init the Neurons
Methods:
* getters and setters
* calculate weighted sum method that uses the previous activation in order to update the current one
* get(int index) method for neurons

## LayerVector extends Vector<Layer>

This will be like all of the other vector classes, putting the methods of layer into a vector

The methods will be the same but with an added index of course



## Neural Networks

now, this is the thing that puts ALL of it together. it actually takes the user values and creates a real network that is trained.

Here is how I want this to work. We will have a interface that defines our Neural networks

This will be our BaseNeuralNetwork. 2 Classes will implement BaseNeuralNetwork interface. 

* the Training Neural Network class which will be used to train the network. it will have a toTrained method to translate it into a
TrainedNeuralNetwork.
* The TrainedNeuralNetwork which only actually implements a few of the methods, only needed to inference with the model. Notable ones include the
calculate method and the getOutputMethod which returns the index of the output neuron that was predicted and a list of the activations 
accociated with each neuron in the output layer.

