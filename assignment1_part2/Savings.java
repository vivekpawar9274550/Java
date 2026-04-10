package assignment1_part2;

public class Savings extends Account{
    private static double min_balance = 10000;
    private final double max_limit = 100000;
    public Savings(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    public void deposit(double amount) throws InvalidAmountException {
        if (amount > max_limit) {
            throw new InvalidAmountException("Maximum deposit limit for Savings is 1 Lakh.");
            // System.out.println("Maximum deposit limit for Savings is 1 Lakh.");
        }
        super.deposit(amount);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if ((balance - amount) < min_balance) {
            throw new InsufficientBalanceException("Must maintain a minimum balance of 10,000.");
            // System.out.println("Must maintain a minimum balance of 10,000.");
        } else {
            super.withdraw(amount);
        }
    }
}
