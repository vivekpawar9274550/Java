package assignment1;

public class Policy {
    public static void displayInsurance(Vehicle vehicle){
        System.out.println("Registration No : " + vehicle.regNo);
        System.out.println("Make/Model : " + vehicle.make);
        System.out.println("Model : " + vehicle.model);
        System.out.println("Vehicle Price : " + vehicle.price);
        System.out.println("Insurance Amount : " + vehicle.calculateInsurance());
    }
}