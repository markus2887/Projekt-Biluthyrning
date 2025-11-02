package com.carrental;

import com.carrental.items.Car;
import com.carrental.items.Item;
import com.carrental.items.SportsCar;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Inventory {
    public List<Item> itemsList = new ArrayList<>();
    List<Car> carList = new ArrayList<>();
    List<SportsCar> scarList = new ArrayList<>();

public void printCars(){
    for( Item item : itemsList ) {
        if( item instanceof SportsCar ) {
            System.out.println("Bilnummer: " + ((Car) item).getId());
            System.out.println("Pris: " + ((Car) item).getPrice());
            System.out.println("Bilmärke: " + ((Car) item).getBrand());
            System.out.println("Modell: " + ((Car) item).getModel());
            System.out.println("Årsmodell: " + ((Car) item).getYear());
            System.out.println("Färg: " + ((Car) item).getColor());
            System.out.println("Sportstolar: " + ((SportsCar) item).getSportSeats() + " " );
            System.out.println("Hästkrafter: " + ((SportsCar) item).getHp() );
            System.out.println("Beskrivning: " + ((Car) item).getDescription());

        }
        else {
            System.out.println("Bilnummer: " + ((Car) item).getId());
            System.out.println("Pris: " + ((Car) item).getPrice());
            System.out.println("Bilmärke: " + ((Car) item).getBrand());
            System.out.println("Modell: " + ((Car) item).getModel());
            System.out.println("Årsmodell: " + ((Car) item).getYear());
            System.out.println("Färg: " + ((Car) item).getColor());
            System.out.println("Beskrivning: " + ((Car) item).getDescription());
        }
        System.out.println();
    }
}
    /* Varför går det inte?
    itemsList.add(new Car(600, "Fint skick. Perfekt för affärsresan.", "Audi", "A4", "2018", "Blå"));
    itemsList.add(new Car(500, "Kördugligt skick. Bra rymlig bil för mycket packning.", "Volvo", "V70", "2012", "Svart"));
    itemsList.add(new SportsCar(5000, "Utsökt skick, En upplevelse du aldrig glömmer.", "Ferrari", "F50", "1997", "Röd", true, "520"));
    itemsList.add(new SportsCar(3000, "Om du vill ha en körupplevelse bortom alla drömmar.", "Porsche", "911 GT3", "2022", "Orange", true, "510"));
    */
}
