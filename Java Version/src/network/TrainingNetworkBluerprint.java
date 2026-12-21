package network;

import layer.Layer;

import java.util.List;

abstract class TrainingNetworkBluerprint implements BaseNeuralNetwork{


    @Override
    public abstract void calculate();

    public abstract void calculate(double... inputs);

    @Override
    public abstract void training();

    @Override
    public abstract void adjust();

    @Override
    public abstract int getQueries();

    @Override
    public abstract void addQueries(int num);

    @Override
    public abstract void setExpectedResults(double... results);

    @Override
    public abstract Layer get(int index);


    @Override
    public abstract Output getOutput();


    @Override
    public abstract boolean reachedMinima();

    public abstract double getCost();
}
