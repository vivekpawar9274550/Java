package assignment1;

public class Bank {
    public static void main(String[] args) {
        Savings s1 = new Savings(10, "DS", 15000);
        System.out.println(s1);
        s1.withdraw(5000); 
        s1.deposit(5000);

        Current c1 = new Current(20, "AS", 100000);
        System.out.println(c1);
        c1.withdraw(10000); 
        c1.deposit(10000);
    }
}
