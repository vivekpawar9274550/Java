package day1;

public class Account {
	private int accid;
    private String name;
    private double balance;
    private static float intrate = 6.5f;
    static{
        System.out.println("In static block 1");
        intrate = 7.5f;
    }
    static{
        System.out.println("In static block 2");
    }

    
    public Account(int accid, String name, int balance) {
        this.accid = accid;
        this.name = name;
        this.balance = balance;
    }
    public double interest;
    public void calculateInterest(){
        interest = (balance * intrate * 0.4)/100;
        System.out.println("Interest earned : " + interest);
    }

    public static void displayInerestRate(){
        System.out.println("Current rate of Interest for: "+ intrate);
    }
    public String toString() {
        return "Account Details: "+ "\n" + "Account Id : "+ accid + "\n" + "Name : " + name + "\n" + "Balance : " + balance + "\n" + "Intrest Ammount: " + interest;
    }

    
}
