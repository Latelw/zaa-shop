package com.pluralsight.builder;

import com.pluralsight.menuitems.Drink;

import java.util.Scanner;

public class DrinkBuilder {
    private Scanner scanner;

    public DrinkBuilder(Scanner scanner) {
        this.scanner = scanner;
    }

    public Drink buildDrink() {
        String flavor = selectFlavor();
        String size = selectDrinkSize();

        return new Drink(flavor,size);
    }
    public String selectDrinkSize() {
        boolean running = true;
        String size = "";
        while (running) {
            try {
                System.out.println("Select Drink Size: ");
                System.out.println("1) Small");
                System.out.println("2) Medium");
                System.out.println("3) Large");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        size = "S";
                        running = false;
                    }
                    case 2 -> {
                        size = "M";
                        running = false;
                    }
                    case 3 -> {
                        size = "L";
                        running = false;
                    }

                    default -> System.out.println("Press 0 to return to the Order Screen");
                }

            } catch (Exception e) {
                System.out.println("Invalid option");
            }
        }
        return size;
    }
    public String selectFlavor() {
        boolean running = true;
        String flavor = "";
        while (running) {
            try {
                System.out.println("Choose a flavor: ");
                System.out.println("1)Cola");
                System.out.println("2)Lemonade");
                System.out.println("3)Iced Tea");
                System.out.println("4)Water");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        flavor = "cola";
                        running = false;
                    }
                    case 2 -> {
                        flavor = "Lemonade";
                        running = false;
                    }
                    case 3 -> {
                        flavor = "Iced Tea";
                        running = false;
                    }
                    case 4 -> {
                        flavor = "Water";
                        running = false;
                    }
                }
            } catch (Exception e) {
                System.out.println("Invalid input");
            }
        }
        return flavor;
    }
}
