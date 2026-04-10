package assignment1_part2;

public class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String message){
        System.out.println(message);
    }
}