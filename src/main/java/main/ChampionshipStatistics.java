package main;

import java.util.HashMap;
import java.util.Map;

public class ChampionshipStatistics {

    public static double guessAveragePoints() {
        int totalPoints = ChampionshipManager.countAllThePoints();
        int totalDrivers = ChampionshipManager.totalDriversEver;
        if (totalDrivers == 0) return 0;
        return (double) totalPoints / totalDrivers;
    }

    public static String findBestCountry() {
        Map<String, Integer> countryScores = new HashMap<>();
        for (Driver d : ChampionshipManager.grabTheBoss().getSpeedDemons()) {
            String turf = d.getCountry();
            countryScores.put(turf, countryScores.getOrDefault(turf, 0) + d.getTotalpoints());
        }

        String bestTurf = "None";
        int highestScore = -1;
        for (Map.Entry<String, Integer> entry : countryScores.entrySet()) {
            if (entry.getValue() > highestScore) {
                highestScore = entry.getValue();
                bestTurf = entry.getKey();
            }
        }
        return bestTurf;
    }

    public static int countTheRaces() {
        return ChampionshipManager.totalRacesEver;
    }
}
