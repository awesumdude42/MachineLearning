package activation;

public class Activation {

    public static Activator activationMethod = Activator.RELU; // default value

    public static void setActivationMethod(Activator activation) {
        activationMethod = activation;
    }

    public static double sigmoid(double unsquished) {
        return 1 / (1 + Math.pow(Math.E, -unsquished));
    }

    public static double relu(double unsquished) {
        return Math.max(0, unsquished);
    }

    public static double activate(double unsquished) {
        switch (Activation.activationMethod) {
            case RELU:
                return Activation.relu(unsquished);
            case SIGMOID:
                return Activation.sigmoid(unsquished);
        }
        return 0; // will never actually run
    }


}
