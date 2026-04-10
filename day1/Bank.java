package day1;

public class Bank {
    public static void main(String[] args) {
        Account acc = new Account(1, "DS", 1000);
        acc.calculateInterest();
        // acc.displayInerestRate();
        Account.displayInerestRate();
        System.out.println(acc);
        
    }
}
