package day1;

public class Date {
    private int day;
    private String month;
    private int year;

    public void setDay(int day) {
        if(day>0)
            this.day = day;
    }

    public int getDay() {
        return day;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public String getMonth() {
        return month;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getYear() {
        return year;
    }

    public Date(){
    	// day = 1;
    	// month = "Jan";
    	// year = 2026;
        this(1,"Jan",2026);
        // System.out.println("Default Constructor called");
    }

    public Date(int day, String month, int year){
        this.day = day;
        this.month = month;
        this.year = year;
        // System.out.println("Parameterised Constructor called");
    }
    
    public void setDate(int d,String m,int y){
        day = d;
        month = m;
        year = y;
    }
    public void displayDate(){
        System.out.println(day+ "/"  + month + "/" + year);
    }

    public String toString(){
        return day+ "/"  + month + "/" + year;
    }
}
