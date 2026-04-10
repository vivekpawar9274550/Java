package assignment1;

public class TwoWheelerInterface extends VehicleInterface implements Rentable{
    protected float insuranceRate;

    public TwoWheelerInterface(int regNo, String make, String model, float price, float insuranceRate) {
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
            return hrs * 300;
        } 
        else {
            return (3 * 300) + ((hrs - 3) * (300 + 100)); 
        }
    }   
}
