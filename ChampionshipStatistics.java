import java.util.*;

public class ChampionshipStatistics {
    //calculates average points per driver
    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        int total = 0;

        if (drivers.size() == 0) {
            return 0;
        }
        
        for (Driver driver : drivers) {
            total += driver.getPoints();
        }

        return (double) total / drivers.size();
    }

    //finds country with highest point total
    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        int maxPoints = 0;
        String bestCountry = "";
        Map<String, Integer> countryPoints = new HashMap<String, Integer>();

        for (Driver driver : drivers) {
            String country = driver.getCountry();
            int points = driver.getPoints();

            if (countryPoints.containsKey(country)) {
                countryPoints.put(country, countryPoints.get(country) + points);
            } else {
                countryPoints.put(country, points);
            }
        }

        for (Map.Entry<String, Integer> entry : countryPoints.entrySet()) {
            if (entry.getValue() > maxPoints) {
                maxPoints = entry.getValue();
                bestCountry = entry.getKey();
            }
        }
        return bestCountry;
    }

    //returns number of races held
    public static int getTotalRacesHeld() {
        return ChampionshipManager.totalRaces;
    }
}
