package assignment1_part2;

public class Current extends Account{
    private static double max_withdraw_limit = 50000;
    private final double max_deposit_limit = 500000;
    
    public Current(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void deposit(double amount) throws InvalidAmountException {
        if (amount > max_deposit_limit) {
            throw new InvalidAmountException("Maximum deposit limit for Savings is 5 Lakh.");
            // System.out.println("Error: Maximum deposit limit for Current is 5 Lakh.");
        } 
        super.deposit(amount);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > max_withdraw_limit) {
            throw new InsufficientBalanceException("Must maintain a minimum balance of 50,000.");
            // System.out.println("Cannot withdraw more than 50,000 at a time.");
        } 
        super.withdraw(amount);
    }
}
