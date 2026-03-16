public abstract class RallyCar {
    private String make;
    private String model;
    private int horsepower;

    //constructor for a new rally car
    public RallyCar(String make, String model, int horsepower) {
        this.make = make;
        this.model = model;
        this.horsepower = horsepower;
    }

    //getters for the car maker, car model and car horsepower
    public String getMake() {
        return this.make;
    }

    public String getModel() {
        return this.model;
    }

    public int getHorsepower() {
        return this.horsepower;
    }

    //abstract, the two types of rally cars that inherit from this class will implement their own methods for calculating performance
    public abstract double calculatePerformance();
}
