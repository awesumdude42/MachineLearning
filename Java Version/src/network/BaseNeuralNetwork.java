package network;

import layer.Layer;

public interface BaseNeuralNetwork {

    void calculate();

    void calculate(double... inputs);

    void adjust();

    void inference();

    int getQueries();

    void addQueries(int num);

    void setExpectedResults(double... results);

    Layer get(int index);

    Output getOutput();

    boolean reachedMinima();

    double getCost();


}
