package assignment1;

public class Admin {
    public static void main(String[] args) {       
        Vehicle [] vehicles = new Vehicle[2];
        vehicles[0] = new TwoWheeler(10, "BMW", "1000R", 1000, 5);
        vehicles[1] = new FourWheeler(20, "BWM",  "M3", 2000, 10);

        for(int i = 0 ; i< vehicles.length;i++){
            // Task 1
            System.out.println("\nTask 1 \nInsurance amount : " + vehicles[i].calculateInsurance());

            // Task 2
            System.out.println("\nTask 2 \nVehicle Report :");
            Policy.displayInsurance(vehicles[i]);
        }
    }
}