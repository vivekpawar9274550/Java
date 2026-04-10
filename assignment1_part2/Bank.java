package assignment1_part2;

public class Bank {
    public static void main(String[] args) throws InvalidAmountException , InsufficientBalanceException{
        Savings s1 = new Savings(10, "DS", 15000);
        System.out.println(s1);
        try{
            s1.withdraw(-5000); 
            s1.deposit(5000);
        }
        catch (InvalidAmountException | InsufficientBalanceException e){
            System.out.println(e);
        }

        Current c1 = new Current(20, "AS", 100000);
        System.out.println(c1);
        try{
            c1.withdraw(10000); 
            c1.deposit(10000);
        }
        catch(InvalidAmountException | InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
        
        
    }
}
