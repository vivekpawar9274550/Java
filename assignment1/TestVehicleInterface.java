package assignment1;

import java.util.Scanner;

public class TestVehicleInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TwoWheelerInterface bike = new TwoWheelerInterface(101, "Ducati", "Panigale", 25000, 5);
        FourWheelerInterface car = new FourWheelerInterface(201, "Tesla", "Model S", 80000, 10);

        System.out.print("Enter number of hours for Two-Wheeler rent: ");
        int bikeHrs = sc.nextInt();
        
        System.out.print("Enter number of hours for Four-Wheeler rent: ");
        int carHrs = sc.nextInt();

        System.out.println("Rent: Rs. " + bike.rent(bikeHrs));
        
        System.out.println("Rent: Rs. " + car.rent(carHrs));

        sc.close();
    }
}
