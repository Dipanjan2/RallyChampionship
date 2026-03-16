package main;

import java.util.*;

public class ChampionshipStatistics {

    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers.isEmpty()) return 0;
        int total = 0;
        for (Driver d : drivers) total += d.getPoints();
        return (double) total / drivers.size();
    }

    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        Map<String, Integer> countryPoints = new HashMap<>();
        for (Driver d : drivers) {
            countryPoints.merge(d.getCountry(), d.getPoints(), Integer::sum);
        }
        return countryPoints.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("None");
    }

    public static int getTotalRacesHeld() {
        return ChampionshipManager.getInstance().getTotalRaces();
    }
}