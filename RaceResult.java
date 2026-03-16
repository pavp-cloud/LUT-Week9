import java.util.*;

public interface RaceResult {
    //record the results of a driver's race (the driver, their position in the race and their point total)
    void recordResult(Driver driver, int position, int points);

    //getter for points a driver earned
    int getDriverPoints(Driver driver);

    //getter for list of drivers that participated in a race
    List<Driver> getResults();

}
