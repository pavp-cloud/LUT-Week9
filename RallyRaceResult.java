import java.util.*;


public class RallyRaceResult implements RaceResult {
    private String raceName;
    private String location;
    private Map<Driver, Integer> results;

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        results = new LinkedHashMap<>(); // preserves insertion order
    }

    public String getRaceName() {
        return raceName;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public void recordResult(Driver driver, int position, int points) {
        results.put(driver, points); 
        driver.addPoints(points);   
    }

    //Get the points earned by a driver in this race
    @Override
    public int getDriverPoints(Driver driver) {
        return results.getOrDefault(driver, 0);
    }

    //Return a list of drivers in the order they were recorded
    @Override
    public List<Driver> getResults() {
        return new ArrayList<>(results.keySet()); 
    }

}
