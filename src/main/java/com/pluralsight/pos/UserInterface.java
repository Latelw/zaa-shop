package com.pluralsight.pos;

import com.pluralsight.builder.DrinkBuilder;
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
import java.util.stream.IntStream;

public class UserInterface {
    private Scanner scanner;
    private Order order;
    private ReceiptWriter writer;
    private PizzaBuilder pizzaBuilder;
    private DrinkBuilder drinkBuilder;

    public UserInterface() {

        this.scanner = new Scanner(System.in);
        this.pizzaBuilder = new PizzaBuilder(scanner);
        this.drinkBuilder = new DrinkBuilder(scanner);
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
                System.out.println("5) Remove Item");
                System.out.println("0) Cancel Order");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> addPizza();
                    case 2 -> addDrink();
                    case 3 -> addGarlicKnot();
                    case 4 -> {
                        checkOut();
                        running = false;
                    }
                    case 5 -> removeItem();
                    case 0 -> {
                        cancelOrder();
                        running = false;
                    }
                    default -> System.out.println("Invalid Option");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. (0-5 only)");
                scanner.nextLine();
            }


        }
    }

    public void addPizza() {
        Pizza pizza = pizzaBuilder.buildPizza();
        order.addItem(pizza);

    }

    public void addDrink() {
        Drink drink = drinkBuilder.buildDrink();
        order.addItem(drink);

        System.out.println(drink.getSize() + drink.getFlavor() + " added to your cart!");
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

    public void removeItem() {

        while (!order.getList().isEmpty()) {

            System.out.println("Select an item to remove: ");
            IntStream.range(0, order.getList().size()).forEach(i -> System.out.println((i + 1)
                    + order.getList().get(i).getDetails()));
            System.out.println("0) Back");
            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 0) {
                return;
            }
            if (choice < 1 || choice > order.getList().size()) {
                System.out.println("Invalid option");
                return;
            }
            MenuItem selectedItem = order.getList().get(choice - 1);
            order.getList().remove(selectedItem);

            System.out.println("Item has been removed");
        }
    }

}










