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

## ChainVector

This class is a vector, but it does not extend the Vector class. This is because it fits a different purpose.

It takes a LayerVector and initializes the object so that you can just specify the indices, and it sets the multiplier


## BackpropNeuron

This neuron does not extend Neuron because otherwise, it would give more values that we need

This neuron suits one purpose. To store updated weight and bias multipliers for each neuron. It utilizes the LayerType enum
to figure out which neuron it is. It will have 2 constructors. 

* BackpropNeuron(double weight, double bias,double neuronIndex, double layerIndex)
* BackpropNeuron(LayerType type, double value, double neuronIndex, double layerIndex)


The first one is for hidden neurons. It has a weight, bias and layerType. Because this constructor has both a weight and 
bias, it is automatically known that the neuron is hidden.

The second one is for output/input neurons. This they both only have one value, either a weight or bias. The LayerType enum
dictates if the weight or bias of the neuron should be assigned to "value".


alright, so update! I have made some changes to the constructors. Now, it only has the first constructor, because we don't
need input neurons, and we use endweights for backprop so we dont need just a bias for the output neurons. I did kinda
forget that weights need to be a list cus thats how neural networks work...

So, I will update that now!
## BackpropNeuronVector extends Vector<BackpropNeuron>

This is a vector for the BackpropNeuron. This is for the vectors in the neurons.




## Neural Networks

now, this is the thing that puts ALL of it together. it actually takes the user values and creates a real network that is trained.

Here is how I want this to work. We will have a interface that defines our Neural networks

This will be our BaseNeuralNetwork. 2 Classes will implement BaseNeuralNetwork interface. 

* the TrainingNeuralNetwork class which will be used to train the network. it will have a toTrained method to translate it into a
TrainedNeuralNetwork.
* The TrainedNeuralNetwork which only actually implements a few of the methods, only needed to inference with the model. Notable ones include the
calculate method and the getOutputMethod which returns the index of the output neuron that was predicted and a list of the activations 
accociated with each neuron in the output layer

### TrainingNeuralNetwork

as I am writing this, I have already done a lot of the class. The last part is the training / backpropagation. 

There are two types of training methods:

* stochastic gradient descent, which adjusts each weight and bias according to each training example
* batch based gradient descent, calculates the adjusted weights across every training batch, or mini batch

to store this information, we need a "latestCost" which holds, well, the latest cost. We also want a cost vector that lets
you access the cost of a certain training example. This should also be the case for our output. 

I also want to move the activations into the neural network, but that involves updating the constructor of like everything, so I'm gonna do 
that after implementing everything all of the surface level stuff like the stochastic picker and stuff :)

I also need to actually implement the backpropagation algorithm! I actually understand it now, so it isn't that hard :P

#### Backpropagation!

backpropagation is the heart of a neural network. It is how it trains. The idea, is to find how much a certain weight or bias influences
the output. This is done by finding a gradient vector of the cost function, which is an x dimensional vector where x is number of weights
and biases. The gradient vector is the direction of steepest ascent to lower the cost, so to descend, you just relfect the vector by multiplying 
each value by -1. There are two ways to train a model. Stochastic gradient descent is a method that runs through every training example
and adjust the values of the weights and biases right there, and then run through another test case, again and again, until the cost 
reaches a certain amount, the number of training examples the network has trained on exceeds a certain amount of queries, or an algorithm 
decides that the cost has been minimized to the fullest. The second method, is batch based. This one only adjusts the values at the end of a training 
epoch. The weights are adjusted based on the average of all of the gradients. The difference is that the weights are only 
updated at the end of a batch so the training process is different. The training can end based on any of the previous methods except.

The gradient vector is calculated using partial derivatives of the cost with respect to the weights and biases. each value in the vector
is a weight or bias's partial derivatives. this is either dC/dW or dC/dB where C is the cost, B is the bias, and B is the bias.

A weight of a certain function can be expressed with the chain rule. In the (output - 1)th layer, There is the derivative for the 
weights and the biases

dC/dW = dZ/dW * dA/dZ * dC/dA
dC/dB = dZ/dB * dA/dZ * dC/dA


Now, let's talk about how the derivatives are actually calculated. 

for the weights, 

dZ/dW = a_(l-1) where a_(l-1) is the activation of the previous neuron, or the connection of A to the previous layer

dA/dZ = activation'(z) where activation' is the derivative of the activation function and z is the unactivated value of the neuron

dC/dA = 2(A - y)^2  where A is the activated value of the neuron and y is the expected result of the neuron

for the biases, the only thing that changes from the weight equation is:

dZ/dB = 1

so, the equation for a weight's gradient is a_(l-1) * activation'(z) * 2(A - y)

and the equation for the bias is activation'(z) * 2(A - y)

There are a few more things that we need to address. We have been talking about the output layers and the weights connecting them to
it, but what about the neurons before the penultimate neuron? Most of the things are the same. But, there are two different things with
the previous neurons. So, the first thing, is, what is the equation for them?


So, let's look at the weights:

dZ/dW * dA/dZ * dZ_(l + 1)/dA * v, soo essentially, the first 2 are the same, dZ_(l + 1) is the unactivated value of the next neuron,
it's derivative equates to w_(l + 1), the weight of the current neuron. then, v is the value of the things in the chain rule.


There is one last thing to talk about. What about multiple neurons? When a weight touches a neuron that has more than one connection, the 
v of that neuron is dZ_((l + 1),1)/dA * v_1 + ... + dZ_((l + 1),x)/dA * v_y, where x is the index of the neuron in it's 
vector, and y is the derivative of all of the weights. 

#### The Method(Stochastic)

So it is great that we have all of that math and all, but how do we actually implement this into a training algorithm?

So, we will first start out with stochastic, because there is less to keep track of 

we will first start by adjusting the weights, then the biases in the next loop

weight loop:


we need a way to keep track of the previous values in the chain, we can do this with a 3d array.
The rows represent the weight layers. there will be layerLength - 1 rows because the input neurons don't have end weights.
The columns are each neuron.
The [INSERT 3D DIMENSION NAME] is the carried on chain rule component of that weight.


loop through "weight layers" and initialize the 3d array. Then use the math above to calculate the section and add the 
chain rule segment when needed.

How do we loop through the weight layers? well, just don't include the input layer in the loop. and loop through the
actual layers.

If the neuron is the output layer, we need to calculate the initial dC/dW, otherwise, we calculate the other equation.

Essentially: for weights connecting to output layer, we use 

dC/dW = dZ/dW * dA/dZ * dC/dA

and for weights connecting to any other layer, we just use

dZ/dW * dA/dZ * dZ_(l + 1)/dA * v

where v is every term in the previous thing except the relevant derivative of dZ/dW

so, for a weight right behind the weights connecting to the output layer, v = dA/dZ * dC/dA

then, the v for the layer behind that would be dA/dZ * dZ_(l + 1)/dA * v and so on.

Now, the last step is just to sum up the stuff for multiple neurons and it will be fine!

The weight loop is fully done, now we need to figure out the bias loop

the difference between biases and the weights is only the first term.



Bias loop:

there are two equations:

for the output layer:

dC/dB = dZ/dB * dA/dZ * dC/dA

for the hidden layers:

dC/dB = dZ/dB * dA/dZ * dZ_(l + 1)/dA * v

now, dZ/dB = 1, so the equations would really only be 

dA/dZ * dC/dA

and

dA/dZ * dZ_(l + 1)/dA * v

We already get this from earlier, so it is pretty simple to just incorporate it into our loop.

One thing that has to change though, is that the weights update as soon as their gradient is found, this will interfere with
dZ_(l + 1)/dA as the value of it is a weight.


How can we fix this? well, essentially, the gradient vector isn't being calculated, we are calculating the gradient of each 
individual weight and updating it immediately. So, we will need to calculate the gradient vector of the entire function
Now, we know the problem, what is the solution?, we can create a list of lists. This lets us add two lists to the big list.
The first list will contain the weights from the weight loop. The next list will be, you guessed it! the biases. Now, after both
biases and weights have been added to the list, we can just loop through each list and finally update it in one final weight and bias loop.

We will also make a type class that stores a weight and bias of each neuron, called a BackpropNeuron. At the current time, 
it is not explained above, but I will outline it above after talking about a few other stuff below.

#### The Method(Batch-Based)

So, the batch based method. How does it work? Essentially, the math of the thing is the same. We have outlined most of the math 
already, the main principal is how the values adjust. The idea, is to "rebrand" the adjust method to "training", and have a
separate adjust function that just adjusts the values based on the gradient vector. The Network will have another instance
variable added for the gradients. This will be a list of all the gradients that need to be calculated. At the end of the
loops in the training method, it adds the full gradient to the array. Then, instead of setting the new values of the weights
and baises of the network in the training method, we use the adjust method. Using the gradients vector, we can tell whether
the user is using batch based or stochastic based on the length of the vector. Now, we can eliminate the need for a 
DescentMethod enum, so we can just get rid of that!


alright, so we have outlined how it works, but what about the algorithm idea. Stochastic gradient descent is really 
easy because we just loop through the layers, then neurons, then weights, then, just update the multiplier of the weight!

The issue with batch based, is that you need to get the average of EVERY weight and bias. So, how would we do that?

So, we need a full gradient vector. This can just be a backpropNeuronMatrix, which stores each neuron.

then, each loop, we can update the neurons by adding values of the neurons.  Then, at the end, we just divide the sum
by the length of the gradient vector.


#### ActivationMethod

Now, we are going to make the activationMethod a local variable. This involves adding methods to layers and neurons.





