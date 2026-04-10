package assignment1;

public class FourWheeler extends Vehicle{
    protected float insuranceRate;

    public FourWheeler(int regNo, String make, String model, float price, float insuranceRate) {
        super(regNo, make, model, price);
        this.insuranceRate = insuranceRate;
    }

    @Override
    public float calculateInsurance() {
        return price * (insuranceRate/100);
    }
}