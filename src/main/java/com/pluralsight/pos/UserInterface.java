package com.pluralsight.pos;

import com.pluralsight.builder.PizzaBuilder;
import com.pluralsight.menuitems.Drink;
import com.pluralsight.menuitems.GarlicKnots;
import com.pluralsight.menuitems.MenuItem;
import com.pluralsight.menuitems.Pizza;
import com.pluralsight.receiptmanager.ReceiptWriter;
import com.pluralsight.toppings.Cheese;
import com.pluralsight.toppings.Meat;
import com.pluralsight.toppings.Sauce;
import com.pluralsight.toppings.Topping;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private Order order;
    private ReceiptWriter writer;
    private PizzaBuilder pizzaBuilder;

    public UserInterface() {

        this.scanner = new Scanner(System.in);
        this.pizzaBuilder = new PizzaBuilder(scanner);
    }

    public void cancelOrder() {
        order.getList().clear();
        displayHome();
    }

    public void displayHome() {
        boolean running = true;
        while (running) {
            try {
                System.out.println("============== HOME ==============");
                System.out.println("1) New Order");
                System.out.println("0) Exit");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        order = new Order();
                        displayOrderScreen();
                        running = false;
                    }
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option");
                }
            } catch (Exception e) {
                System.out.println("Incorrect input");
            }
        }
    }

    public void displayOrderScreen() throws IOException {
        //Repeat menu structure
        boolean running = true;
        while (running) {
            try {
                System.out.println("============== Order ==============");
                System.out.println("Select from the following: ");
                System.out.println("1) Add Pizza");
                System.out.println("2) Add Drink");
                System.out.println("3) Add Garlic Knots");
                System.out.println("4) Checkout");
                System.out.println("0) Cancel Order");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> order.addItem(pizzaBuilder.buildPizza());
                    case 2 -> addDrink();
                    case 3 -> addGarlicKnot();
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
            } catch (Exception e) {
                System.out.println("Invalid input. (0-4 only)");
                scanner.nextLine();
            }


        }
    }

    public void addDrink() {
        String flavor = selectFlavor();
        String size = selectDrinkSize();
        order.addItem(new Drink(flavor, size));

        System.out.println(size + " " + flavor + " added to your cart!");
    }

    public String selectFlavor() {
        boolean running = true;
        String flavor = "";
        String size = "";
        while (running) {
            try {
                System.out.println("Choose a flavor: ");
                System.out.println("1)Cola");
                System.out.println("2)Lemonade");
                System.out.println("3)Iced Tea");
                System.out.println("4)Water");
                System.out.println("0) Back");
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
                    case 0 -> {
                        displayOrderScreen();
                        running = false;
                    }
                }
            } catch (Exception e) {
                System.out.println("Invalid input");
            }
        }
        return flavor;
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
                System.out.println("0) Back");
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
                    case 0 -> {
                        displayOrderScreen();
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

    public void addGarlicKnot() {
        order.addItem(new GarlicKnots());
        System.out.println("Garlic Knots added!");
    }


    public void checkOut() {
        boolean running = true;

        while (running) {
            try {

                writer = new ReceiptWriter(order);
                System.out.println(writer.writeReceipt());

                System.out.println("Would you like to proceed to checkout?");
                System.out.println("1.) Y");
                System.out.println("2.) N");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        writer.saveReceipt();
                        System.out.println("Thank you for choosing the ZaaShop!");
                        displayHome();
                        running = false;
                    }
                    case 2 -> {
                        displayOrderScreen();
                        running = false;
                    }
                    default -> {
                        return;
                    }
                }
            } catch (Exception e) {
                System.out.println("Press 2 to go back to Order menu.");
            }

        }

    }

    public Order displayOrder() {
        Order currentOrder = new Order();
        for (MenuItem menuItem : order.getList()) {
            currentOrder.addItem(menuItem);
        }
        return currentOrder;

    }
}









