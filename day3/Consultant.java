package day3;

public class Consultant implements TaxPayer{
    
    @Override
    public double calculateTax(){
        System.out.println("In consultant class 1000");
        return 1000;
    }
}