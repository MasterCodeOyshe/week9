package main;

import java.util.LinkedHashMap;
import java.util.Map;

public class RallyRaceResult implements RaceResult {
    private String raceLocation;
    private Map<Driver, Integer> podiumFinishers;

    public RallyRaceResult(String raceLocation) {
        this.raceLocation = raceLocation;
        this.podiumFinishers = new LinkedHashMap<>();
    }

    @Override
    public void recordTheCarnage(Driver dude, int score) {
        podiumFinishers.put(dude, score);
        dude.gimmeMorePoints(score);
    }

    @Override
    public void spillTheBeans() {
        System.out.println("Race: " + raceLocation);
        int position = 1;
        for (Map.Entry<Driver, Integer> entry : podiumFinishers.entrySet()) {
            System.out.println("Position " + position + ": " + 
                entry.getKey().getName() + " - " + entry.getValue() + " points");
            position++;
        }
    }
}
