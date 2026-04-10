package day4;

import day3.Date;

public class Car implements Cloneable{
    private String make;
    private String model;
    private double price;
    private Date manDate; // has-A

    public Car(String make, String model, double price, Date manDate) {
        this.make = make;
        this.model = model;
        this.price = price;
        this.manDate = manDate;
    }

    /*
    A Copy Constructor creates a deep copy by initializing a new instance with the field values of an existing object.
    For mutable objects like Date, it ensures independence by using the new keyword to allocate separate memory for the nested fields.
    */

    public Car(Car other) {
        this.make = other.make;
        this.model = other.model;
        this.price = other.price;
        this.manDate = new Date(other.manDate.getDay(), other.manDate.getMonth(), other.manDate.getYear());
    }
    
    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Date getManDate() {
        return manDate;
    }

    public void setManDate(Date manDate) {
        this.manDate = manDate;
    }
    
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "Car [make=" + make + ", model=" + model + ", price=" + price + ", manDate=" + manDate + "]";
    }

}
