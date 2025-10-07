package it.start2impact.model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Product {
    private int id;
    private String name;
    private Date entryDate;
    private String price;
    private String brand;
    private boolean available;

    public Product(){
    }

    public Product(int id, String name, Date entryDate, String price, String brand, boolean available) {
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

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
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

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.ITALY);
        return "Product{" +
                "id = " + id +
                ", name = '" + name + '\'' +
                ", entryDate = " + sdf.format(this.entryDate) +
                ", price = " + price +
                ", brand = '" + brand + '\'' +
                ", availabl e =" + (available? "YES" : "NO") +
                '}';
    }
}
