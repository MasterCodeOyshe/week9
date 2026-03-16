package main;

import java.util.ArrayList;
import java.util.List;

public class ChampionshipManager {
    private static ChampionshipManager theBigBossInstance;

    private List<Driver> speedDemons;
    private List<RaceResult> chaoticEvents;

    public static int totalDriversEver = 0;
    public static int totalRacesEver = 0;

    private ChampionshipManager() {
        speedDemons = new ArrayList<>();
        chaoticEvents = new ArrayList<>();
    }

    public static ChampionshipManager grabTheBoss() {
        if (theBigBossInstance == null) {
            theBigBossInstance = new ChampionshipManager();
        }
        return theBigBossInstance;
    }

    public void registerSpeedDemon(Driver d) {
        speedDemons.add(d);
        totalDriversEver++;
    }

    public void addChaoticEvent(RaceResult r) {
        chaoticEvents.add(r);
        totalRacesEver++;
    }
    
    public List<Driver> getSpeedDemons() { return speedDemons; }
    public List<RaceResult> getChaoticEvents() { return chaoticEvents; }


    public static void shoutStandings() {
        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        List<Driver> drivers = grabTheBoss().getSpeedDemons();
        for (int i = 0; i < drivers.size(); i++) {
            Driver d = drivers.get(i);
            System.out.println((i + 1) + ". " + d.getName() + " (" + 
                               d.getCountry() + "): " + d.getTotalpoints() + " points");
        }
    }

    public static Driver findTheTopDog() {
        Driver topDog = null;
        int maxPoints = -1;
        for (Driver d : grabTheBoss().getSpeedDemons()) {
            if (d.getTotalpoints() > maxPoints) {
                maxPoints = d.getTotalpoints();
                topDog = d;
            }
        }
        return topDog;
    }

    public static int countAllThePoints() {
        int total = 0;
        for (Driver d : grabTheBoss().getSpeedDemons()) {
            total += d.getTotalpoints();
        }
        return total;
    }
}