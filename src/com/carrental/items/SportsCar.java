package com.carrental.items;

public class SportsCar extends Car {
    private static int objectCount = 100;
    private int id;
private boolean sportSeats;
private String hp;

public SportsCar() {
}

public SportsCar(double price, String description, String brand, String model, String year, String color, boolean sportSeats, String hp) {
    super(price, description, brand, model, year, color);
    this.sportSeats = sportSeats;
    this.hp = hp;
    this.id = objectCount;
    objectCount++;
}

public int getId() {
    return id;
}

public int getObjectCount() {
    return objectCount;
}

public boolean getSportSeats() {
    return sportSeats;
}

public void setSportSeats(boolean SportSeats) {
    this.sportSeats = SportSeats;
}
public String getHp() {
    return hp;
}
public void setHP(String Hp) {
    this.hp = hp;
}



}
