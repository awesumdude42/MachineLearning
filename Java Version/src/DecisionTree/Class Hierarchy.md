# Hello! Welcome to the Class Hierarchy!

Let's first start out by defining, what is a Decision Tree?

A decision tree is a type of machine learning that classifies.

Similar to a neural network, it assigns a certain "class" to the input value. A neural network however, is
much more complex. It takes specifically numerical values, runs the inputs through layers of neurons and gives
a numerical output, usually between 0 and 1, describing how confident it was in its answer.


A decision tree is slightly different. It classifies data based on "conditions".

## How Decision Trees Work

So! How does it work. A Decision Tree is compromised of _Nodes_. These nodes can be two different things.

A _Leaf_ and a _Decision_. A Decision Tree has as many Decisions as it needs until it ends in two Leafs.

So, what is a leaf and a decision? 

First, let's talk about how a decision tree works. It starts off with a dataset. This dataset has different 
_Fields_. Based on the (numeric) values of the fields, the tree uses boolean operators on these fields, one at a time
until the dataset can to be classified. For example, if you gave a decision tree a dataset of 2 classes, and 1 value for
each class. Let's say

class: green
 value(s): 1

class: red
 value(s):3

the decision tree would be if input >= 2, class is red, otherwise the class is green.

When there are more data values that are overlapping, it repeats this formula until it finds the perfect conditions
to classify all of its training values.

Now, let's talk about the nodes!

A node is either a decision or leaf. A decision holds a boolean value, the condition of a node. 
A leaf, is an endpoint to a decision tree. It classifies a certain dataset into a class.

A general rule to nodes are that leafs are pure, and nodes are impure. Purity represents the mixture of 
classes. A pure node means that the node only carries one class. A leaf is pure, because it is an endpoint, 
and classifies all the data it holds into a certain class . A decision is impure because it has a mixed set of data,
and it uses conditions to classify them.

How does the tree know what conditions are right?

Here's, the thing. It doesn't. It loops through all possible values to the _n_th decimal place in order to figure out
the correct conditions. It finds ideal conditions through entropy. An algorithm denoted as 

summ(  -p_i * log(p_i)   )

The summation is the addition of every single class that appears. and p_i is the probability of each class.
For the log, we will use log_2 because it is standard in a lot of libraries

For example, if you have our dataset from above, you get the equation

-0.5 * log_2(0.5) + -0.5 * log_2(0.5)

= -0.5 * -1 + -0.5 * -1

= 0.5 + 0.5

= 1

The lower the entropy, the better it the condition is. 1 is the highest possible entropy. A 50-50 split.

The entropy of a leaf is 0.

the probability of the leaf's class appearing is 1. Since only 1 class appears in the thing, there is no summation.

only -1 * log_2(1)

log_2(1) is 0, so the entropy of a leaf is always 0.


To find the best possible condition, you need to find the information gain. The information gain 
is the 

E(parent) - (w1 * E(C1)) + (w2 * E(C2))

E is entropy. The w's are weights corresponding to the amount of data in each node compared to the parent.
A parent node is the condition node that resulted in the two child nodes, C1 and C2.


Here is an example of information gain:


                                Parent(10:green,10:red) E: 1
                                            /\
                                           /  \
                                          /    \ 
                            Child 1(4:Red):E 0     Child 2(6:Red,10:Green) E: 0.95

Let's first find the weights.
The weight for the first child is 4/20, because it is the amount of data in the node over the parent amount.
The weight for the second child is 16/20 for the same reason.

Now, the information gain is 

1 - 0 + 16/20 * 0.95

= 1 - 0.76
= 0.24

After looping through every possible condition of a certain node, we choose the condition with the 
highest information gain.


SOOO That's all of the math behind the decision Trees! Much, much simpler than neural networks and all of it's 
partial derivatives and linear algebra :).


## Field

This class is a one-valued "HashMap" that stores the field's name and its double value

## FieldVector extends Vector<Field>

this class adds the getter and setter methods of the Field class.
It also adds one more thing. An overload of the parent Vector class's get method that
acts as a HashMap's get function. Letting people get a Field value through the name, or if the name was not
passed in the constructor, you can use an index