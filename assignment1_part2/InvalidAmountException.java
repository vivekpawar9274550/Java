package assignment1_part2;

public class InvalidAmountException extends Exception{
    public InvalidAmountException(String message){
        System.out.println(message);
    }
}