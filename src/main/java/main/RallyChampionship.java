package main;

import java.util.List;

public class RallyChampionship {
    public static void main(String[] args) {

        GravelCar gravelCar = new GravelCar("Toyota", "GR Yaris", 380, 22.5);
        AsphaltCar asphaltCar = new AsphaltCar("Hyundai", "i20 N", 380, 18.4);

        ChampionshipManager manager = ChampionshipManager.getInstance();

        Driver ogier = new Driver("Sébastien Ogier", "France", gravelCar);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", gravelCar);
        Driver tanak = new Driver("Ott Tänak", "Estonia", gravelCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyväskylä");
        race1.recordResult(ogier, 1, 25);
        race1.recordResult(tanak, 2, 18);
        race1.recordResult(rovanpera, 3, 15);
        race1.recordResult(neuville, 4, 12);
        manager.addRaceResult(race1);

        ogier.setCar(asphaltCar);
        rovanpera.setCar(asphaltCar);
        tanak.setCar(asphaltCar);

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        race2.recordResult(rovanpera, 1, 25);
        race2.recordResult(neuville, 2, 18);
        race2.recordResult(ogier, 3, 15);
        race2.recordResult(tanak, 4, 12);
        manager.addRaceResult(race2);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        List<Driver> standings = ChampionshipManager.getDriverStandings();
        for (int i = 0; i < standings.size(); i++) {
            Driver d = standings.get(i);
            System.out.println((i + 1) + ". " + d.getName() + " (" + d.getCountry() + "): " + d.getPoints() + " points");
        }

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver();
        System.out.println(leader.getName() + " with " + leader.getPoints() + " points");

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld());
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers()));
        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: " + ChampionshipManager.getTotalChampionshipPoints());

        System.out.println("\n===== RACE RESULTS =====");
        for (RallyRaceResult race : manager.getRaces()) {
            System.out.println("Race: " + race.getRaceName() + " (" + race.getLocation() + ")");
            List<Driver> raceDrivers = race.getResults();
            for (int i = 0; i < raceDrivers.size(); i++) {
                Driver d = raceDrivers.get(i);
                System.out.println("  Position " + (i + 1) + ": " + d.getName() + " - " + race.getDriverPoints(d) + " points");
            }
        }

        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + gravelCar.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar.calculatePerformance());
    }
}