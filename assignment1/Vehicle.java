package assignment1;

public abstract class Vehicle {
    protected int regNo;
    protected String make, model;
    protected float price;

    public Vehicle(int regNo, String make, String model, float price) {
        this.regNo = regNo;
        this.make = make;
        this.model = model;
        this.price = price;
    }

    public abstract float calculateInsurance();

    @Override
    public String toString() {
        return "Vehicle Details : RegNo = " + regNo + ", Make = " + make + ", Model = " + model + ", Price = " + price;
    }
}