public class AsphaltCar extends RallyCar {
    private double downforce;

    //constructor for new Asphalt Car
    public AsphaltCar(String make, String model, int horsepower, double downforce) {
        super(make, model, horsepower); //super calls RallyCar constructor
        this.downforce = downforce;
    }

    //getter for downforce
    public double getDownforce() {
        return this.downforce;
    }

    //returns performance rating through a formula; assignment pdf wasn't specific about what algorithms to calculate with so I just use a simple formula
    public double calculatePerformance() {
        return getHorsepower() + downforce;
    }
}
