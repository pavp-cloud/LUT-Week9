import java.util.*;


public class ChampionshipManager {
    private static ChampionshipManager instance; //singleton instance
    private List<Driver> drivers;
    private List<RallyRaceResult> races;
    public static int totalDrivers = 0;
    public static int totalRaces = 0;

    //default constructor for singleton set to private
    private ChampionshipManager() {
        drivers = new ArrayList<Driver>();
        races = new ArrayList<RallyRaceResult>();
    }

    //returns single instance, creates a new one if it doesn't exist
    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    //adds a driver, increments driver count
    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++;
    }

    //adds a race, increments race count
    public void addRaceResult(RallyRaceResult result) {
        races.add(result);
        totalRaces++;
    }

    //getters
    public List<Driver> getDrivers() {
        return this.drivers;
    }

    public List<RallyRaceResult> getRaces() {
        return this.races;
    }

    public List<Driver> getDriverStandings() { //first sorts the drivers by their points
        for (int i = 0; i < drivers.size(); i++) {
            for (int j = i + 1; j < drivers.size(); j++) {
                if (drivers.get(j).getPoints() > drivers.get(i).getPoints()) {
                    Driver temp = drivers.get(i);
                    drivers.set(i, drivers.get(j));
                    drivers.set(j, temp);
                }
            }
        }
        return drivers;
    }

    //finds the driver with the most points
    public static Driver getLeadingDriver() {
        int maxPoints = -1;
        Driver leader = null;
        ChampionshipManager championshipManagerInstance = getInstance();

        for (Driver driver : championshipManagerInstance.getDrivers()) {
            if (driver.getPoints() > maxPoints) {
                maxPoints = driver.getPoints();
                leader = driver;
            }
        }
        return leader;
    }

    //returns total championship points
    public static int getTotalChampionshipPoints() {
        int total = 0;
        ChampionshipManager championshipManagerInstance = getInstance();
        for (Driver driver : championshipManagerInstance.getDrivers()) {
            total += driver.getPoints();
        }
        return total;
    }
}
