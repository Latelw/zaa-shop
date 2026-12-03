package com.pluralsight.pos;

import com.pluralsight.menuitems.Pizza;
import com.pluralsight.receiptmanager.ReceiptWriter;
import com.pluralsight.toppings.Meat;
import com.pluralsight.toppings.Sauce;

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
        String choice = "";
        int input;
        boolean running = true;
        Pizza newPizza = new Pizza(selectPizzaCrust(), selectPizzaSize());
        newPizza.setSauce(selectSauce());
        try {
            while (running) {
                System.out.println("Would you like to add toppings?");
            }

        } catch (Exception e) {
            System.out.println("Invalid option");
        }

    }
    public List<Meat> selectMeat() {
        List<Meat> meats = new ArrayList<>();
        int choice;
        boolean running = true;
        Meat pepperoni = new Meat("Pepperoni", false);
        Meat sausage = new Meat("Sausage", false);
        Meat ham = new Meat("Ham", false);
        Meat bacon = new Meat("Bacon", false);
        Meat chicken = new Meat("Chicken", false);
        Meat meatball = new Meat("Meatballs", false);
        try {
            while (running) {
                System.out.println("Select the topping you would like to add: ");
                System.out.printf("%-12s %-10s %-25s ","8\"", "12\"", "16\"");
                System.out.printf("%-12s %-10s %-25s","+$1.00","+$2.00","+$3.00");
                System.out.println("1) Pepperoni");
                System.out.println("2) Sausage");
                System.out.println("3) Ham");
                System.out.println("4) Bacon");
                System.out.println("5) Chicken");
                System.out.println("6) Meatball");
                System.out.println("0) Finished");
                choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> meats.add(pepperoni);
                    case 2 -> meats.add(sausage);
                    case 3 -> meats.add(ham);
                    case 4 -> meats.add(bacon);
                    case 5 -> meats.add(chicken);
                    case 6 -> meats.add(meatball);
                    case 0 -> running = false;
                    default -> System.out.println("Choose 0 to finish adding to your order.");

                }
            }
        } catch (Exception e) {
            System.out.println("Invalid Option");
        }
        return meats;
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
    public Sauce selectSauce() {
        String sauce = "";
        int choice;
        boolean running = true;

        try {
            while (running) {
                System.out.println("=====Sauces=====");
                System.out.println("Select a sauce: ");
                System.out.println("1) Marinara");
                System.out.println("2) Alfredo");
                System.out.println("3) Pesto");
                System.out.println("4) BBQ");
                System.out.println("5) Buffalo");
                System.out.println("6) Olive Oil");
                choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> {sauce = "Marinara"; running = false;}
                    case 2 -> {sauce = "Alfredo"; running = false;}
                    case 3 -> {sauce = "Pesto"; running = false;}
                    case 4 -> {sauce = "BBQ"; running = false;}
                    case 5 -> {sauce = "Buffalo"; running = false;}
                    case 6 -> {sauce = "Olive Oil"; running = false;}
                    default -> System.out.println("It's not Zaa without the sauce, try again");
                }
            }
        } catch (Exception e) {
            System.out.println("Invalid option ()");
        }
        return new Sauce(sauce);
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








