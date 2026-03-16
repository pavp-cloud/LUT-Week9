public class GravelCar extends RallyCar {
    private double suspensionTravel;

    //constructor for new Gravel Car
    public GravelCar(String make, String model, int horsepower, double suspensionTravel) {
        super(make, model, horsepower); //super calls RallyCar constructor
        this.suspensionTravel = suspensionTravel;
    }

    //getter for suspension
    public double getSuspensionTravel() {
        return this.suspensionTravel;
    }

    //returns performance rating through a formula; assignment pdf wasn't specific about what algorithms to calculate with so I just use a simple formula
    public double calculatePerformance() {
        return getHorsepower() * 0.5 + suspensionTravel * 3;
    }
}
