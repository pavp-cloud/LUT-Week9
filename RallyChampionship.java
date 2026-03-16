public class RallyChampionship {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance(); //gets the singleton championship manager

        //creates the 2 cars of 2 different types
        RallyCar gravelCar = new GravelCar("Toyota", "123", 500, 5.0);
        RallyCar asphaltCar = new AsphaltCar("Bentley", "456", 300, 10.0);

        //creates the drivers
        Driver ogier = new Driver("Sebastien Ogier", "France", gravelCar);
        Driver rovanpera = new Driver("Kalle Rovanpera", "Finland", gravelCar);
        Driver tanak = new Driver("Ott Tanak", "Estonia", asphaltCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        //registering all the drivers
        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        //creating the first race
        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyvaskyla");

        //recording individual driver results
        race1.recordResult(ogier,1,25);
        race1.recordResult(tanak,2,18);
        race1.recordResult(rovanpera,3,15);
        race1.recordResult(neuville,4,12);

        //adding those results
        manager.addRaceResult(race1);

        //swapping out the car after one race and before the next
        ogier.setCar(asphaltCar);

        //creating a second race
        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");

        //recording individual driver results for the second race
        race2.recordResult(rovanpera,1,25);
        race2.recordResult(neuville,2,18);
        race2.recordResult(ogier,3,15);
        race2.recordResult(tanak,4,12);

        //adding the results of the second race
        manager.addRaceResult(race2);

        //displaying complete driver standings with their name, country and point total
        int position = 1;
        for (Driver driver : manager.getDriverStandings()) {
            System.out.println(position + ". " + driver.getName() + " (" + driver.getCountry() + "): " + driver.getPoints() + " points");
            position++;
        }

        //displaying the championship leader by points
        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver();
        System.out.println(leader.getName() + " with " + leader.getPoints() + " points");

        //displaying championship statistics
        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.totalDrivers);
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld());
        System.out.println("Average Points Per Driver: " + ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers()));
        System.out.println("Most Successful Country: " + ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: " + ChampionshipManager.getTotalChampionshipPoints());

        //displaying results for each race
        System.out.println("\n===== RACE RESULTS =====");
        for (RallyRaceResult raceResult : manager.getRaces()) {
            System.out.println("Race: " + raceResult.getRaceName() + " (" + raceResult.getLocation() + ")");
            int racePosition = 1;
            for (Driver driver : raceResult.getResults()) {
                int points = raceResult.getDriverPoints(driver);
                System.out.println("Position " + racePosition + ": " +
                driver.getName() + " - " + points + " points");
                racePosition++;
            }
        }   
        
        //calculating and displaying the performance of the cars
        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + gravelCar.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar.calculatePerformance());
    }
}
