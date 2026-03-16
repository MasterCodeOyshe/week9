package main;

public class AsphaltCar extends RallyCar {
    public AsphaltCar(String brandNameBling, String shinyModelName, int angryPonies) {
        super(brandNameBling, shinyModelName, angryPonies);
    }

    @Override
    public double howFastCanGoVroom() {
        return this.horsepower * 1.5; 
    }
}
