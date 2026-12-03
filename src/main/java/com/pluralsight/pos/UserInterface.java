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
        int choice;
        try {
            choice = scanner.nextInt();
            boolean running = true;
            while (running) {
                switch (choice) {
                    case 1 -> {
                        order = new Order();
                        displayOrderScreen();
                        running = false;
                    }
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option");
                }
            }
        } catch (Exception e) {
            System.out.println("Incorrect input");
        }
    }

    public void displayOrderScreen() {
        System.out.println("Order\n");

        //Repeat menu structure
        try {

            boolean running = true;
            while (running) {
                System.out.println("Order\n");
                System.out.println("Select from the following: ");
                System.out.println("1) Add Pizza");
                System.out.println("2) Add Drink");
                System.out.println("3) Add Garlic Knots");
                System.out.println("4) Checkout");
                System.out.println("0) Cancel Order");
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> addPizza();
                    case 2 -> addDrink();
                    case 3 -> addGarlicKnot();
                    case 4 -> {checkOut();running = false;}
                    case 0 -> {cancelOrder();running = false;}
                    default -> System.out.println("Invalid Option");
                }
            }

        } catch (Exception e) {
            System.out.println("Invalid option (0-4 only)");
        }
    }

    public void addPizza() {
        Pizza pizza = new Pizza(selectPizzaCrust(), selectPizzaSize());

    }

    public String selectPizzaCrust() {
        String crust = "";
        int input;
        boolean running = true;
        try {
            while (running){
                System.out.println("Select a crust type: ");
                System.out.println("1) Regular");
                System.out.println("2) Thin Crust");
                System.out.println("3) Thick Crust");
                System.out.println("4) Cauliflower");
                input = scanner.nextInt();

                switch (input) {
                    case 1 -> {
                        crust = "Regular";
                        running = false;
                    }

                    case 2 -> {
                        crust = "Thin Crust";
                        running = false;
                    }
                    case 3 -> {
                        crust = "Thick Crust";
                        running = false;
                    }
                    case 4 -> {
                        crust = "Cauliflower";
                        running = false;
                    }
                    default -> System.out.println("Invalid option, try again.");

                }

            }
        } catch (Exception e) {
            System.out.println("Invalid option (1-4 only)");
        }

        return crust;
    }

    /*public void addPizza() {
        int choice;
        boolean running;
        //Move constructor to the end, save results in a temp variable and then construct object after.
        Pizza pizza = new Pizza("", "");
        try {
            System.out.println("Size: ");
            System.out.println("1) Small (8\")");
            System.out.println("2) Medium (12\")");
            System.out.println("3) Large(16\")");
            choice = scanner.nextInt();
            running = true;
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
        } catch (Exception e) {
            System.out.println("Invalid Option");
        }
        running = true;

        try {
            choice = scanner.nextInt();
           // running = true;
            while (running) {
                System.out.println("Choose a crust type: ");
                System.out.println("1) Regular");
                System.out.println("2) Thin Crust");
                System.out.println("3) Thick Crust");
                System.out.println("4) Cauliflower");

                switch (choice) {
                    case 1 -> {
                        pizza.setCrustType("Regular");
                        running = false;
                    }

                    case 2 -> {
                        pizza.setCrustType("Thin Crust");
                        running = false;
                    }
                    case 3 -> {
                        pizza.setCrustType("Thick Crust");
                        running = false;
                    }
                    case 4 -> {
                        pizza.setCrustType("Cauliflower");
                        running = false;
                    }
                    default -> System.out.println("Invalid option, try again.");

                }

            }
        } catch (Exception e) {
            System.out.println("Invalid option");
        }
        System.out.println("Would you like Stuffed Crust for no extra cost?\n1) Y\n2) N");
       try {

           choice = scanner.nextInt();
           switch (choice) {
               case 1 -> pizza.setStuffed(true);
               case 2 -> pizza.setStuffed(false);
           }
       } catch (Exception e) {
           System.out.println("Invalid option");

       }
    }*/
    public String selectPizzaSize() {
        boolean running = true;
        String size = "";
        int input;
        try {
            while (running) {
                System.out.println("Choose a Size: ");
                System.out.println("1) Small (8\")");
                System.out.println("2) Medium (12\")");
                System.out.println("3) Large(16\")");
                input = scanner.nextInt();

                switch (input) {
                    case 1 -> {
                        size = "8\"";
                        running = false;

                    }
                    case 2 -> {
                        size = "12\"";
                        running = false;
                    }
                    case 3 -> {
                        size = "16\"";
                        running = false;
                    }
                    default -> System.out.println("Please select from the menu.");
                }
            }

        } catch (Exception e) {
            System.out.println("Invalid input");
        }
        return size;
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








