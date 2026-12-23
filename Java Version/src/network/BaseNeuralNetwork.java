package network;

import activation.Activation;
import activation.Activator;
import layer.Layer;

import java.util.List;

public interface BaseNeuralNetwork {

    void calculate();

    void calculate(double... inputs);

    void training();

    void adjust();

    void inference();

    int getQueries();

    void addQueries(int num);

    void setExpectedResults(double... results);

    Layer get(int index);

    Output getOutput();

    boolean reachedMinima();

    double getCost();

    Activator getActivationMethod();

    void setActivationMethod(Activator method);

}
