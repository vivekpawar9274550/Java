package day3;

public class Date {

    private int day;
    private String month;
    private int year;

    public Date(int day, String month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public boolean equals(Object o) {
        Date d = (Date) o;
        if (this.day == d.day && this.month.equals(d.month) && this.year == d.year) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        // final int prime = 31;
        // int result = 1;
        // result = prime * result + day;
        // result = prime * result + ((month == null) ? 0 : month.hashCode());
        // result = prime * result + year;
        // return result;

        // if objects are same then there hashcode is same always. However if object
        // have same hashcode then it is not necessary that the ojects are also same.
        int prime = 13;
        return prime * (this.day + this.month.hashCode() + this.year);
    }

    @Override
    public String toString() {
        return "Date [day=" + day + ", month=" + month + ", year=" + year + "]";
    }
}
