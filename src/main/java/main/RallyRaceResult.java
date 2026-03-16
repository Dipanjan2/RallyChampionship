package main;

import java.util.*;

public class RallyRaceResult implements RaceResult {
    private String raceName;
    private String location;
    private Map<Driver, Integer> results;
    private List<Driver> finishOrder;

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new LinkedHashMap<>();
        this.finishOrder = new ArrayList<>();
    }

    public String getRaceName() { return raceName; }
    public String getLocation() { return location; }

    @Override
    public void recordResult(Driver driver, int position, int points) {
        results.put(driver, points);
        finishOrder.add(driver);
        driver.addPoints(points);
    }

    @Override
    public int getDriverPoints(Driver driver) {
        return results.getOrDefault(driver, 0);
    }

    @Override
    public List<Driver> getResults() {
        return finishOrder;
    }
}