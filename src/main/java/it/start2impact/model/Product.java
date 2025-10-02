package it.start2impact.model;

import java.util.Date;

public class Product {
    private int id;
    private String name;
    private Date entryDate;
    private double price;
    private String brand;
    private boolean available;

    public Product(){
    }

    public Product(int id, String name, Date entryDate, double price, String brand, boolean available) {
        this.id = id;
        this.name = name;
        this.entryDate = entryDate;
        this.price = price;
        this.brand = brand;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
