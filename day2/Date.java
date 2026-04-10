package day2;

public class Date {
    private int day;
    private Month month;
    private int year;

    public Date(int day, Month month, int year){
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public String toString(){
        return day+ "/"  + month + "/" + year;
    }
}

