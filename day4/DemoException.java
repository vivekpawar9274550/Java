package day4;

public class DemoException {
    public static void main(String[] args) {
        try{
            int dividend = Integer.parseInt(args[0]);
            int divisor = Integer.parseInt(args[1]);
            int result = dividend/divisor;
            System.out.println(result);
        }
        catch (ArithmeticException e){
            System.out.println(e);
        }
        catch (NumberFormatException e){
            System.out.println(e.getMessage());
        }
        catch (ArrayIndexOutOfBoundsException e){
            e.printStackTrace();
        }
        
    }
}
