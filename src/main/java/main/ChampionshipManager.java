package main;

import java.util.*;

public class ChampionshipManager {
    private static ChampionshipManager instance;
    private List<Driver> drivers;
    private List<RallyRaceResult> races;
    private static int totalDrivers = 0;
    private static int totalRaces = 0;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++;
    }

    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
        totalRaces++;
    }

    public static List<Driver> getDriverStandings() {
        List<Driver> sorted = new ArrayList<>(getInstance().drivers);
        sorted.sort((a, b) -> b.getPoints() - a.getPoints());
        return sorted;
    }

    public static Driver getLeadingDriver() {
        return getDriverStandings().get(0);
    }

    public static int getTotalChampionshipPoints() {
        int total = 0;
        for (Driver d : getInstance().drivers) total += d.getPoints();
        return total;
    }

    public List<RallyRaceResult> getRaces() { return races; }
    public List<Driver> getDrivers() { return drivers; }
    public int getTotalRaces() { return totalRaces; }
    public static int getTotalDrivers() { return totalDrivers; }
}