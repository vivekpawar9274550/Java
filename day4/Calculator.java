package day4;

public class Calculator {
    public static void main(String[] args) {
        try{
            Math.divide(args[0], args[1]);
        }
        // multi catch block
        catch(ArithmeticException | NumberFormatException | ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("In Finally block -> Always executes");
        }
        
    }
}
