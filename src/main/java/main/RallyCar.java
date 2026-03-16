package main;

public abstract class RallyCar {
    protected String make;
    protected String shinyModelName;
    protected int horsepower;

    public RallyCar(String make, String shinyModelName, int horsepower) {
        this.make = make;
        this.shinyModelName = shinyModelName;
        this.horsepower = horsepower;
    }

    public abstract double howFastCanGoVroom();
    
    public String getCarDetails() {
        return make + " " + shinyModelName + " (" + horsepower + " HP)";
    }
}