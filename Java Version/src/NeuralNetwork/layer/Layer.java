package NeuralNetwork.layer;

import NeuralNetwork.activation.Activator;
import NeuralNetwork.neurons.HiddenNeuron;
import NeuralNetwork.neurons.InputNeuron;
import NeuralNetwork.neurons.Neuron;
import NeuralNetwork.vector.NeuronVector;
import NeuralNetwork.vector.WeightVector;
import NeuralNetwork.weight.Weight;

public class Layer {

    private NeuronVector neurons;
    private LayerType type;
    private Activator activationMethod;


    /**
     * Layer of a Neural Network in order to make the Network properly function.
     * @param type the type of neuron according to the LayerType enum,
     *             INPUT,HIDDEN,OUTPUT
     * @param neurons the NeuronVector that the layer uses. the type of the Neurons must match the LayerType enum
     */
    public Layer(LayerType type, NeuronVector neurons){

        this.type = type;
        this.neurons = neurons;
        this.activationMethod = Activator.RELU;//default
    }




    public LayerType getType(){
        return this.type;
    }

    //default NeuronVector methods


    /**
     * set the startWeights of a certain Neuron in the NeuronVector
     * @param index the index of the Neuron to reset the weights to
     * @param weights the new WeightVector to set the thing to
     */
    public void setStartWeights(int index,WeightVector weights){
        neurons.setStartWeights(index,weights);
    }


    /**
     * set a weight of a certain StartWeight in a Neuron
     * @param vectorIndex the index of a neuron in its Vector
     * @param weight the weight that you want to change
     * @param index the index of the weight
     */
    public void setStartWeight(int vectorIndex, Weight weight, int index){
        neurons.setStartWeight(vectorIndex,weight,index);
    }


    /**
      gets the startweights from a certain
     * @param index the index of the neuronWeightVector
     * @return the startWeights WeightVector
     */
    public WeightVector getStartWeights(int index){
        return neurons.getStartWeights(index);
    }


    /**
     * set the multiplier of a certain startWeight. This makes the other Weight with the same reference be changed too
     * @param vectorIndex the index of the Neuron that the weight belongs to
     * @param index the index of the weight in it startWeights Vector
     * @param multiplier the new multiplier is set
     */
    public void setStartMultiplier(int vectorIndex,int index,double multiplier){
        neurons.setStartMultiplier(vectorIndex,index,multiplier);
    }


    /**
     * set the endWeights of a certain Neuron in the NeuronVector
     * @param index the index of the Neuron to reset the weights to
     * @param weights the new WeightVector to set the thing to
     */
    public void setEndWeights(int index,WeightVector weights){
        neurons.setEndWeights(index,weights);
    }

    /**
     * set the multiplier of a certain endWeight. This makes the other Weight with the same reference be changed too
     * @param vectorIndex the index of the Neuron that the weight belongs to
     * @param index the index of the weight in it endWeights Vector
     * @param multiplier the new multiplier is set
     */
    public void setEndMultiplier(int vectorIndex,int index, double multiplier){
        neurons.setEndMultiplier(vectorIndex,index,multiplier);
    }


    /**
     * set a weight of a certain endWeight in a Neuron
     * @param vectorIndex the index of a neuron in its Vector
     * @param weight the weight that you want to change
     * @param index the index of the weight
     */
    public void setEndWeight(int vectorIndex, Weight weight, int index){
        neurons.setEndWeight(vectorIndex, weight, index);
    }


    /**
     gets the endWeights from a certain
     * @param index the index of the neuron's WeightVector
     * @return the endWeights WeightVector
     */
    public WeightVector getEndWeights(int index){
        return neurons.getEndWeights(index);
    }


    //InputNeuron methods

    /**
     * Get the input of a certain Input Neuron.
     * Throws exception if the layer's type is not INPUT
     * @param index the index of the neuron to get the input
     * @return the input of the neuron
     */
    public double getInput(int index){
        if(type != LayerType.INPUT) {
            throw new IllegalArgumentException("Must be an input layer to run this method");
        }
        return ((InputNeuron) neurons.get(index)).getInput();
    }

    /**
     * set the input of a neuron in a layer in order to run a new inference or train the model.
     * throws an exception if the type of the layer isnt INPUT
     * @param index the index of the neuron to modify
     * @param input the new input to set the neuron to,
     */
    public void setInput(int index, int input){
        if(type != LayerType.INPUT) {
            throw new IllegalArgumentException("Must be an input layer to run this method");
        }
        ((InputNeuron) neurons.get(index)).setInput(input);
    }

    // HiddenNeuron / OutputNeuron methods


    /**
     * gets the Z, or unactivated values of the neuron
     * @param index the index of the neuron to access
     * @return the Z value
     */
    public double getZ(int index){
        if(type == LayerType.INPUT) {
            throw new IllegalArgumentException("Must be an output or hidden layer to run this method");
        }
        return ((HiddenNeuron) neurons.get(index)).getZ();
    }


    /**
     * the set the unactivated value after calculating the weighted sums
     * @param index the index of the neuron to modify
     * @param Z the new Z value set
     */
    public void setZ(int index,double Z){
        if(type == LayerType.INPUT) {
            throw new IllegalArgumentException("Must be an output or hidden layer to run this method");
        }
        ((HiddenNeuron) neurons.get(index)).setZ(Z);

        activate(index);
    }


    /**
     * set the Z value of the thing
     * @param index the index of the neuron to modify
     * @param Z the new Z value to set
     * @param activating a boolean value denoting whether or not to re-activate the neuron
     */
    public void setZ(int index,double Z,boolean activating){
        if(type == LayerType.INPUT) {
            throw new IllegalArgumentException("Must be an output or hidden layer to run this method");
        }
        ((HiddenNeuron) neurons.get(index)).setZ(Z,activating);
    }


    /**
     * activate a neuron
     * @param index the index of the neuron to activate
     */
    public void activate(int index){
        if(type == LayerType.INPUT) {
            throw new IllegalArgumentException("Must be an output or hidden layer to run this method");
        }
        ((HiddenNeuron) neurons.get(index)).activate();
    }


    /**
     * get a certain Neuron in the Vector
     * @param index the index of the Neuron
     * @return the Neuron at the certain index
     */
    public Neuron getNeuron(int index){
        return neurons.get(index);
    }

    /**
     * @return the Vector of Neurons in the layer
     */
    public NeuronVector getNeurons(){
        return neurons;
    }


    /**
     * set the bias of a specific neuron
     * @param index the index of the neuron to modify
     * @param bias the new bias to set
     */
    public void setBias(int index, double bias){
        ((HiddenNeuron)neurons.get(index)).setBias(bias);
    }


    /**
     * get the bias of a neuron
     * @param index the neuron to access
     * @return the bias of the specific neuron
     */
    public double getBias(int index){
        return ((HiddenNeuron)neurons.get(index)).getBias();
    }


    /**
     * Weighted sum calculation, uses matrix multiplication
     * @param prevNeurons the neuronVector of the previous layer
     */
    public void setWeightedSums(NeuronVector prevNeurons){
        //loop through all neurons

        if(this.type == LayerType.INPUT) throw new IllegalArgumentException("You cannot assign weighted sums to input neurons");

        for(int i = 0; i < neurons.length(); i++){
            Neuron neuron = neurons.get(i);
            double weightedSum  = 0;

            //loop through all prevNeurons

            for(int j = 0; j < prevNeurons.length();j++){
                //get prev neuron
                Neuron prevNeuron = prevNeurons.get(j);
                if(prevNeuron instanceof InputNeuron)
                    //endweights are organised by the order of the previous row, so this call works without needing
                    // to access the start and end indices
                    weightedSum += ((InputNeuron) prevNeuron).getInput() * neuron.getEndWeights().getMultiplier(j);
                else
                    weightedSum += ((HiddenNeuron) prevNeuron).getA() * neuron.getEndWeights().getMultiplier(j);
            }

            //add the bias after the weighted sums
            weightedSum += ((HiddenNeuron) neuron).getBias();
            //set Z of current neuron
            ((HiddenNeuron) neuron).setZ(weightedSum);
        }//repeat for every neuron in the layer
    }

    public void setActivationMethod(Activator activationMethod){
        this.activationMethod = activationMethod;
        //set activation methods of the all neurons
        for(int n = neurons.length() - 1; n > 0; n--){
            ((HiddenNeuron)neurons.get(n)).setActivationMethod(activationMethod);
        }
    }

    public Activator getActivationMethod(){
        return this.activationMethod;
    }

}
