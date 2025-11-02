package com.carrental;

import com.carrental.items.Car;
import com.carrental.items.SportsCar;
import com.carrental.service.MembershipService;
import com.carrental.service.RentalService;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MembershipService mService = new MembershipService();
        RentalService rService = new RentalService();
        Inventory inv = new Inventory();

        mService.addMember ("Adam", 1 ,"2025-10-30");
        mService.addMember ("Bosse", 1, "");
        mService.addMember ("Cole", 2, "");
        mService.addMember ("David", 2, "");
        inv.itemsList.add(new Car(600, "Fint skick. Perfekt för affärsresan.", "Audi", "A4", "2018", "Blå"));
        inv.itemsList.add(new Car(500, "Kördugligt skick. Bra rymlig bil för mycket packning.", "Volvo", "V70", "2012", "Svart"));
        inv.itemsList.add(new SportsCar(5000, "Utsökt skick, En upplevelse du aldrig glömmer.", "Ferrari", "F50", "1997", "Röd", true, "520"));
        inv.itemsList.add(new SportsCar(3000, "Om du vill ha en körupplevelse bortom alla drömmar.", "Porsche", "911 GT3", "2022", "Orange", true, "510"));
        int choice;
        LocalDateTime dateNow = LocalDateTime.now();


        do {

            System.out.println();
            System.out.println("Biluthyrning");
            System.out.println();
            System.out.println("1. Lägg till medlemmar");
            System.out.println("2. Sök medlemmar");
            System.out.println("3. Ta bort medlemmar");
            System.out.println("4. Ändra medlemmar");
            System.out.println("5. Lista/filtrera items");
            System.out.println("6. Boka/hyr bil");
            System.out.println("7. Avsluta uthyrning");
            System.out.println("8. Summera intäkter");
            System.out.println("9. Avsluta");

            choice = scanner.nextInt();



            switch (choice) {
                case 1:
                    System.out.println("Lägg till Medlemmar");

                    System.out.println("Namn");
                    scanner.nextLine();
                    String name = scanner.nextLine();
                    System.out.println("Level (1-2)");
                    int level = scanner.nextInt();
                    mService.addMember(name, level, "");
                    System.out.println("Medlem " + name + " skapad");
                    mService.showMembers();
                    scanner.next();
                    break;
                case 2:
                    System.out.println();
                    System.out.println("Sök medlem, ange namn:");

                    String seek = scanner.next();

                    Member found = mService.findMemberByName(seek);

                    if (found != null) {
                        System.out.println("Hittad medlem: ID: " + found.getId() + " Namn: " + found.getName() + " Nivå: " + found.getLevel() + " Historik: " + found.getHistory());
                    } else {
                        System.out.println("Ingen medlem med det namnet.");
                    }


                    scanner.next();
                    break;
                case 3:
                    System.out.println();
                    mService.showMembers();
                    System.out.println();
                    System.out.println("Ta bort medlem, ange Namn:");
                    String delMember = scanner.next();
                    mService.deleteMember(delMember);
                    mService.showMembers();
                    scanner.next();
                    break;
                case 4:
                    System.out.println();
                    mService.showMembers();
                    System.out.println();
                    System.out.println("Ändra medlem, ange namn på medlemmen du vill ändra:");
                    String nameChange = scanner.next();
                    Member found3 = mService.findMemberByName(nameChange);
                    System.out.println("Namn");
                    scanner.nextLine();
                    String name2 = scanner.nextLine();
                    System.out.println("Level (1-2)");
                    int level2 = scanner.nextInt();
                    mService.updateMember(found3.getId(), name2, level2, "");
                    System.out.println("Medlem " + name2 + " uppdaterad");
                    System.out.println();
                    mService.showMembers();
                    scanner.next();
                    break;
                case 5:
                    System.out.println();
                    System.out.println("Bilar i lager för uthyrning:");

                    /* Funkar inte
                    for (Item item : inv.itemsList) {
                        item.getHk ??
                    }*/


                    inv.printCars();



                    scanner.next();
                    break;
                case 6:
                    System.out.println();
                    System.out.println("Hyr bil:");
                    inv.printCars();

                    System.out.println("Skriv namn på den som vill boka/hyra bilen:");
                    scanner.nextLine();
                    String name3 = scanner.nextLine();
                    System.out.println("Skriv bilnummer:");
                    int carNr = scanner.nextInt();
                    System.out.println("Skriv pris:");
                    double price9 = scanner.nextDouble();
                    System.out.println("Skriv Starttid:");
                    scanner.nextLine();
                    String start = scanner.nextLine();
                    System.out.println();

                    Member found4 = mService.findMemberByName(name3);

                    rService.addRental(name3, carNr, start, "", price9, 0, found4.getLevel(), 0);

                    rService.showRentals();

                    scanner.nextLine();
                    break;

                case 7:
                    rService.showRentals();
                    System.out.println();
                    System.out.println("Avsluta bokning, ange id på bokningen som du vill avsluta:");

                    int endB = scanner.nextInt();
                    //Member found4 = mService.findMemberByName(nameChange);
                    System.out.println("Ange slutdatum och tid:");
                    scanner.nextLine();
                    String endtimeFinal = scanner.nextLine();
                    System.out.println("Ange antal dagar som du hyrde bilen:");
                    int daysToRent = scanner.nextInt();
                    rService.updateRental(endB, endtimeFinal, daysToRent);


                    System.out.println();
                    rService.showRentals();
                    scanner.nextLine();
                    break;
                case 8:
                    System.out.println();
                    System.out.println("Summerade intäkter:");
                    scanner.nextLine();
                    rService.showRevenue();
                    scanner.nextLine();
                    break;
                case 9:
                    System.out.println("Avslutar...");
                    System.exit(1);
                    break;
                default:
                    System.out.println("Ogiltigt menyval");

            }
        }
        while (choice != 9);

    }
}