package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {



    }
    public Order createOrder() {
        return null; }
    public void cancelOrder() {}
    public void displayHome() {
        System.out.println("HOME\n");
        System.out.println("1) New Order");
        System.out.println("0) Exit");
        boolean running = true;
        while (running){
            switch (scanner.nextInt()){
                case 1 -> displayOrderScreen();
                case 0 -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
    }
    public void displayOrderScreen() {
        System.out.println("Order\n");

    }
    public void addPizza(){}
    public void addDrink() {}
    public void addGarlicKnot() {}
    public void selectTopping() {}

}
