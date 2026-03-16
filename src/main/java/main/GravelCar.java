package main;

public class GravelCar extends RallyCar {
    public GravelCar(String brandNameBling, String shinyModelName, int angryPonies) {
        super(brandNameBling, shinyModelName, angryPonies);
    }

    @Override
    public double howFastCanGoVroom() {
        return this.horsepower * 1.1; 
    }
}