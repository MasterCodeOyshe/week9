package main;

public class Driver {
    private String name;
    private String country;
    private int totalpoints; 
    private RallyCar mySweetRide; // Dependency Injection!

    public Driver(String name, String country, RallyCar mySweetRide) {
        this.name = name;
        this.country = country;
        this.mySweetRide = mySweetRide;
        this.totalpoints = 0; // Starts with zero points
    }

    
    public String getName() { return name; }
    public String getCountry() { return country; }
    public int getTotalpoints() { return totalpoints; }
    public RallyCar getMySweetRide() { return mySweetRide; }

    public void stealNewCar(RallyCar newRide) {
        this.mySweetRide = newRide;
    }

    public void gimmeMorePoints(int extraJuice) {
        this.totalpoints += extraJuice;
    }
}
