package assignment1;

public class FourWheelerInterface extends VehicleInterface implements Rentable {
    protected float insuranceRate;

    public FourWheelerInterface(int regNo, String make, String model, float price, float insuranceRate) {
        super(regNo, make, model, price);
        this.insuranceRate = insuranceRate;
    }

    @Override
    public float calculateInsurance() {
        return price * (insuranceRate/100);
    }

    @Override
    public float rent(int hrs) {
        if (hrs <= 3) {
            return hrs * 500;
        } else {
            return (3 * 500) + ((hrs - 3) * (500 + 200));
        }
    }
}   
