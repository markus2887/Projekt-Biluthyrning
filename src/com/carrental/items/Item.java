package com.carrental.items;

public abstract class Item {
    private static int objectCount = 1;
    private int id;
    protected double price;
    protected String description;

    public Item(){
    }

    public Item(double price, String description) {
        this.price = price;
        this.description = description;
        this.id = objectCount;
        objectCount++;
    }

    public int getId() {
        return id;
    }

    public int getObjectCount() {
        return objectCount;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
