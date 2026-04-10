package assignment1_part2;

public class Account {
    protected int accNo;
    protected String name;
    protected double balance;
    public Account(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }

    public void deposit(double amount) throws InvalidAmountException{
        if(amount<=0){
            throw new InvalidAmountException("Deposit amount Must be greater the 1(possitive).");
        }
        balance += amount;
        System.out.println("Deposited: " + amount + ". New Balance: " + balance);
    }

    public void withdraw(double amount) throws InsufficientBalanceException{
        if (amount > balance) {
            throw new InsufficientBalanceException("Amount after withdraw will be lower that the minimum balance limit");
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount + ". New Balance: " + balance);
    }

    @Override
    public String toString() {
        return "\nAccount Details : Account Number = " + accNo + ", Name = " + name + ", Balance=" + balance;
    }
}
