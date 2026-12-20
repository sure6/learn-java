package com.leesure;

public class Electronic{
    private String brand;
    private String model;
    private double price;
    public Electronic (String brand, String model, double price) {
        this. brand = brand;
        this. model = model;
        this.price = price;
    }
    public String getBrand () { return brand; }
    public String getModel () { return model; }
    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }
    public String toString() {
        return "品牌：" + brand + "，型号：" + model + "，价格：" + price;
    }
}
class BookTest {
    public static void main(String[] args) {
        Electronic e = new Electronic ("Apple", " iPhone 17", 5999.0);
        e.setPrice(6500.0);
        e.setPrice(- 200.0);
        System.out.println(e);
    }
}


