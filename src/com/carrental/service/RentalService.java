package com.carrental.service;

import com.carrental.*;
import com.carrental.items.Item;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RentalService {
    List<Rental> rentalList = new ArrayList<>();

    PricePolicy NormalPriceP = new NormalPricePolicy();
    PricePolicy Level2PriceP = new Level2PricePolicy();



    double totalRevenue = 0;
    Inventory inventory = new Inventory();
    LocalDateTime dateNow = LocalDateTime.now();


    public void addRental(String name, int car, String startTime, String endTime, double price, double totalPrice, int level, int daysToRent) {
        Rental newRental = new Rental(name, car, startTime, endTime, price, totalPrice, level, daysToRent);
        rentalList.add(newRental);
    }

    public Optional<Rental> findRentalById(int id) {
        return rentalList.stream()
                .filter(m -> m.getId() == id)
                .findFirst();
    }

    public boolean updateRental(int id, String endTime, int daysToRent) {

        Optional<Rental> opt = findRentalById(id);
        if (opt.isPresent()) {
            Rental m = opt.get();
            if (m.getLevel() == 2) {
                double Level2Price = Level2PriceP.calcPrice(m.getPrice());
                m.setTotalprice(Level2Price * daysToRent);
            } else { double NormalPrice = NormalPriceP.calcPrice(m.getPrice());
                m.setTotalprice(NormalPrice * daysToRent);
            }

            m.setEndTime(endTime);
            m.setDaysToRent(daysToRent);
            return true;
        }
        return false;
    }

    public void showRentals() {
        System.out.println("Uthyrningar:");
        for (Rental rental : rentalList) {
            System.out.println("Id: " + rental.getId() + " Namn: " + rental.getName() + " Bil: " + rental.getCar() + " Startdatum: " + rental.getStartTime() + " Slutdatum: " + rental.getEndTime() + " Pris: " + rental.getPrice() + " Totalpris: " + rental.getTotalPrice() + " Medlemsnivå: " + rental.getLevel() + " Hyrdagar: " + rental.getdagar());
        }
    }

    public void showRevenue(){
        for (Rental rental : rentalList) {

            totalRevenue = totalRevenue + rental.getTotalPrice();
        }
        System.out.println(totalRevenue);
        totalRevenue = 0;
    }
}