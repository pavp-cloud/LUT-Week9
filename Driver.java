public class Driver {
    private String name;
    private String country;
    private int points;
    private RallyCar car;

    //constructor for a new driver
    public Driver(String name, String country, RallyCar car) {
        this.name = name;
        this.country = country;
        this.car = car;
        this.points = 0;
    }

    //getters for name, country, points, car
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getPoints() {
        return points;
    }

    public RallyCar getCar() {
        return car;
    }

    //setter for a car, allowing a driver to switch cars if needed
    public void setCar(RallyCar car) {
        this.car = car;
    }

    //adds points to the driver's total
    public void addPoints(int points) {
        this.points += points;
    }

}
