package activation;

public class Activation {


    /**
     * global Activation Method might be moved to Network specific
     */
    public static Activator activationMethod = Activator.RELU; // default value

    /**
     * static setActivationMethod
     * @param activation the Activator enum to change the activationMethod
     */
    public static void setActivationMethod(Activator activation) {
        activationMethod = activation;
    }

    /**
     * sigmoid activation method. takes an x value and plugs it into an S curve.
     * y = 1 is an asymptote, and y = 0 is another one. as x increases, y increases.
     * so lim: x->infinity = 0 and lim: x->-infinity = 0
     * @param unsquished the unsquished value of a neuron
     * @return the activated value of the neuron
     */
    public static double sigmoid(double unsquished) {
        return 1 / (1 + Math.pow(Math.E, -unsquished));
    }

    /**
     * reLU activation method. Returns 0 if the value is less than 0, and x if the value is greater than 0
     * @param unsquished the unsquished value of a neuron
     * @return the activated value of the neuron
     */
    public static double relu(double unsquished) {
        return Math.max(0, unsquished);
    }


    /**
     * @param unsquished the unsquished value to activate, uses a state machine on
     * @return the activated value based on the current state of the global {@code activationMethod}
     */
    public static double activate(double unsquished) {
        switch (Activation.activationMethod) {
            case RELU:
                return relu(unsquished);
            case SIGMOID:
                return sigmoid(unsquished);
        }
        return 0; // will never actually run
    }


}
