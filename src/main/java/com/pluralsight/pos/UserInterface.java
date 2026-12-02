package com.pluralsight.pos;

import com.pluralsight.menuitems.Pizza;
import com.pluralsight.receiptmanager.ReceiptWriter;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private Order order;
    private ReceiptWriter writer;

    public UserInterface() {
        this.scanner = new Scanner(System.in);
    }

    public void cancelOrder() {
    }

    public void displayHome() {
        System.out.println("HOME\n");
        System.out.println("1) New Order");
        System.out.println("0) Exit");

        boolean running = true;
        while (running) {
            switch (scanner.nextInt()) {
                case 1 -> {
                    order = new Order();
                    displayOrderScreen();
                    running = false;
                }
                case 0 -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }

    public void displayOrderScreen() {
        System.out.println("Order\n");

        //Repeat menu structure
        System.out.println("1) Add Pizza");
        System.out.println("2) Add Drink");
        System.out.println("3) Add Garlic Knots");
        System.out.println("4) Checkout");
        System.out.println("0) Cancel Order");

        boolean running = true;
        while (running) {
            switch (scanner.nextInt()) {
                case 1 -> {
                    addPizza();
                    running = false;
                }
                case 2 -> {
                    addDrink();
                    running = false;
                }
                case 3 -> {
                    addGarlicKnot();
                    running = false;
                }
                case 4 -> {
                    checkOut();
                    running = false;
                }
                case 0 -> {
                    cancelOrder();
                    running = false;
                }
                default -> System.out.println("Invalid Option");
            }
        }

    }

    public void addPizza() {
        System.out.println("Size: ");
        System.out.println("1) Small (8\")");
        System.out.println("2) Medium (12\")");
        System.out.println("3) Large(16\")");
        int choice = scanner.nextInt();
        boolean running = true;
        Pizza pizza = new Pizza("","",false);
        while (running) {
            if (choice > 0 && choice < 4) {
                if (choice == 1) {
                    pizza.setPizzaSize("8\"");
                    running = false;
                }
                if (choice == 2) {
                    pizza.setPizzaSize("12\"");
                    running = false;
                }
                if (choice == 3) {
                    pizza.setPizzaSize("16\"");
                    running = false;
                }
            } else {
                System.out.println("Invalid option, try again.");

            }
        }
        System.out.println("Choose a crust type: ");
        System.out.println();

    }




    public void addDrink() {
    }

    public void addGarlicKnot() {
    }

    public void selectTopping() {
    }

    public void checkOut() {
    }


}




