public class OutputNeuron extends HiddenNeuron{

    /**
     * A constructor for the OutputNeuron, a child of the HiddenNeuron
     * it does everything that the Hidden Neurons do, except it doesn't have a
     * startWeight WeightVector becuase there is nothing that goes out of it
     * @param end
     */
    public OutputNeuron(WeightVector end) {
        super(null, end);
    }


}
