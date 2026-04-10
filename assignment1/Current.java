package assignment1;

public class Current extends Account{
    private static double max_withdraw_limit = 50000;
    private final double max_deposit_limit = 500000;
    
    public Current(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void deposit(double amount) {
        if (amount > max_deposit_limit) {
            System.out.println("Error: Maximum deposit limit for Current is 5 Lakh.");
        } else {
            super.deposit(amount);
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > max_withdraw_limit) {
            System.out.println("Cannot withdraw more than 50,000 at a time.");
        } else {
            super.withdraw(amount);
        }
    }

    
    
}
