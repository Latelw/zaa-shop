package com.pluralsight.pos;

import java.util.Scanner;

public class UserInterface {
    private Scanner scanner ;
    private Order order;

    public UserInterface() {
        this.scanner = new Scanner(System.in);
    }

    public void cancelOrder() {}
    public void displayHome() {
        System.out.println("HOME\n");
        System.out.println("1) New Order");
        System.out.println("0) Exit");

        boolean running = true;
        while (running){
            switch (scanner.nextInt()){
                case 1 ->{ order = new Order();
                    displayOrderScreen();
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
        while (running){
            switch (scanner.nextInt()){
                case 1 -> addPizza();
                case 2 -> addDrink();
                case 3 -> addGarlicKnot();
                case 4 -> checkOut();
                case 0 -> cancelOrder();
                default -> System.out.println("Invalid Option");
            }
        }

    }
    public void addPizza(){}
    public void addDrink() {}
    public void addGarlicKnot() {}
    public void selectTopping() {}
    public void checkOut() {}


}
