package com.pluralsight.pos;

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

    public UserInterface() {
        this.scanner = new Scanner(System.in);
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
                    case 1 -> addPizza();
                    case 2 -> addDrink();
                    case 3 -> addGarlicKnot();
                    case 4 -> {checkOut();running = false;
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

    public void addPizza() {
        int input;
        boolean running = true;
        Pizza newPizza = new Pizza(selectPizzaCrust(), selectPizzaSize());
        newPizza.setSauce(selectSauce());
        try {

            while (running) {
                System.out.println("Would you like to add toppings?");
                System.out.println("1)Y\n2)N");
                input = scanner.nextInt();
                scanner.nextLine();
                switch (input) {
                    case 1 -> {
                        newPizza.addTopping(selectTopping());
                    }
                    case 2 -> {
                        System.out.println(newPizza.getDetails());
                        System.out.println("\n================ " +
                                "$" + newPizza.getPrice() + " added to your order." + " ================");
                        order.addItem(newPizza);
                        running = false;
                    }
                    default -> System.out.println("Invalid option (1 and 2 only)");
                }
            }

        } catch (Exception e) {
            System.out.println("Invalid option");
        }


    }

    public List<Meat> selectMeat() {
        List<Meat> meats = new ArrayList<>();
        int choice;
        boolean running = true;

        try {
            while (running) {
                System.out.println("Select the topping you would like to add: ");
                System.out.printf("%-12s %-10s %-15s ", "8\"", "12\"", "16\"\n");
                System.out.printf("%-12s %-10s %-15s", "+$1.00", "+$2.00", "+$3.00\n");
                System.out.println("1) Pepperoni");
                System.out.println("2) Sausage");
                System.out.println("3) Ham");
                System.out.println("4) Bacon");
                System.out.println("5) Chicken");
                System.out.println("6) Meatball");
                System.out.println("0) Finished");
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> createMeat(meats, "Pepperoni");
                    case 2 -> createMeat(meats, "Sausage");
                    case 3 -> createMeat(meats, "Ham");
                    case 4 -> createMeat(meats, "Bacon");
                    case 5 -> createMeat(meats, "Chicken");
                    case 6 -> createMeat(meats, "Meatball");
                    case 0 -> running = false;
                    default -> System.out.println("Choose 0 to finish adding to your order.");

                }
            }
        } catch (Exception e) {
            System.out.println("Invalid Option");
        }
        return meats;
    }

    public void createMeat(List<Meat> meats, String name) {
        for (Meat meat : meats) {
            if (meat.getName().equalsIgnoreCase(name)) {
                System.out.println("Topping already selected.");
                return;
            }
        }
        boolean running = true;
        boolean extra = false;
        int choice;
        try {
            while (running) {
                System.out.println("Would you like to add extra (2x) " + name + "?");

                System.out.printf("%-12s %-10s %-15s ", "|8\"", "|12\"", "|16\"\n");
                System.out.printf("%-12s %-10s %-15s", "|+$0.50", "|+$1.00", "|+$1.50");
                System.out.println();
                System.out.println("1)Y\n2)N");
                choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        extra = true;
                        running = false;
                    }
                    case 2 -> running = false;
                    default -> System.out.println("Invalid Option (1 or 2 only)");
                }
            }

        } catch (Exception e) {
            System.out.println("Invalid Option");

        }
        meats.add(new Meat(name, extra));
        System.out.println(name + " added!");
    }

    public String selectPizzaCrust() {
        String crust = "";
        int input;
        boolean running = true;

        while (running) {
            try {
                System.out.println("Select a crust type: ");
                System.out.println("1) Regular");
                System.out.println("2) Thin Crust");
                System.out.println("3) Thick Crust");
                System.out.println("4) Cauliflower");
                input = scanner.nextInt();
                scanner.nextLine();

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

            } catch (Exception e) {
                System.out.println("Invalid option (1-4 only)");
            }
        }

        return crust;
    }

    public String selectPizzaSize() {
        boolean running = true;
        String size = "";
        int input;
        while (running) {
            try {
                System.out.println("Choose a Size: ");
                System.out.println("1) Small (8\")");
                System.out.println("2) Medium (12\")");
                System.out.println("3) Large(16\")");
                input = scanner.nextInt();
                scanner.nextLine();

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
            } catch (Exception e) {
                System.out.println("Invalid input");
            }

        }
        return size;
    }

    public Sauce selectSauce() {
        String sauce = "";
        int choice;
        boolean running = true;


        while (running) {
            try {
                System.out.println("=====Sauces=====");
                System.out.println("Select a sauce: ");
                System.out.println("1) Marinara");
                System.out.println("2) Alfredo");
                System.out.println("3) Pesto");
                System.out.println("4) BBQ");
                System.out.println("5) Buffalo");
                System.out.println("6) Olive Oil");
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        sauce = "Marinara";
                        running = false;
                    }
                    case 2 -> {
                        sauce = "Alfredo";
                        running = false;
                    }
                    case 3 -> {
                        sauce = "Pesto";
                        running = false;
                    }
                    case 4 -> {
                        sauce = "BBQ";
                        running = false;
                    }
                    case 5 -> {
                        sauce = "Buffalo";
                        running = false;
                    }
                    case 6 -> {
                        sauce = "Olive Oil";
                        running = false;
                    }
                    default -> System.out.println("It's not Zaa without the sauce, try again");
                }
            } catch (Exception e) {
                System.out.println("Invalid option ()");
            }

        }
        return new Sauce(sauce);
    }

    public void addDrink() {
        String flavor = selectFlavor();
        String size = selectDrinkSize();
        order.addItem(new Drink(flavor,size));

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
                    case 1 -> {size = "S";
                        running = false;
                    }
                    case 2 -> {size = "M";
                        running = false;
                    }
                    case 3 -> {size = "L";
                        running = false;
                    }
                    case 0 -> {displayOrderScreen();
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

    public List<Topping> selectTopping() {
        boolean running = true;
        int input;
        List<Topping> toppings = new ArrayList<>();
        while (running) {
            try {
                System.out.println("Select from the following: ");
                System.out.println("1) Regular Toppings");
                System.out.println("2) Premium Toppings ($$$)");
                System.out.println("0) Finished");
                input = scanner.nextInt();
                scanner.nextLine();

                switch (input) {
                    case 1 -> toppings.addAll(selectRegularToppings());
                    case 2 -> toppings.addAll(selectPremiumToppings());
                    case 0 -> running = false;
                    default -> System.out.println("Invalid input");
                }

            } catch (Exception e) {
                System.out.println("Invalid input");
            }
        }

        return toppings;


    }

    public List<Cheese> selectCheese() {
        List<Cheese> cheese = new ArrayList<>();
        int choice;
        boolean running = true;

        while (running) {
            try {
                System.out.println("=====Cheeses=====");
                System.out.println("Select the topping you would like to add (See Pricing below): ");
                System.out.printf("%-12s %-10s %-25s ", "8\"", "12\"", "16\"\n");
                System.out.printf("%-12s %-10s %-25s", "+$0.75", "+$1.50", "+$2.25\n");
                System.out.println("1) Mozzarella");
                System.out.println("2) Parmesan");
                System.out.println("3) Ricotta");
                System.out.println("4) Goat Cheese");
                System.out.println("5) Feta");
                System.out.println("0) Finished");
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> createCheese(cheese, "Mozzarella");
                    case 2 -> createCheese(cheese, "Parmesan");
                    case 3 -> createCheese(cheese, "Ricotta");
                    case 4 -> createCheese(cheese, "Goat Cheese");
                    case 5 -> createCheese(cheese, "Feta");
                    case 0 -> running = false;
                    default -> System.out.println("Choose 0 to finish adding to your order.");

                }
            } catch (Exception e) {
                System.out.println("Invalid Option");
            }
        }
        return cheese;
    }

    public List<Cheese> createCheese(List<Cheese> cheeseList, String name) {
        for (Cheese cheese : cheeseList) {
            if (cheese.getName().equalsIgnoreCase(name)) {
                System.out.println("Topping already selected.");
            }
        }
        boolean running = true;
        boolean extra = false;
        int choice;

        while (running) {
            try {
                System.out.println("Would you like to add extra (2x) " + name + "?");

                System.out.printf("%-12s %-10s %-25s ", "|8\"", "|12\"", "|16\"\n");
                System.out.printf("%-12s %-10s %-25s", "|+$0.30", "|+$0.60", "|+$0.90\n");
                System.out.println();
                System.out.println("1)Y\n2)N");
                choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        extra = true;
                        running = false;
                    }
                    case 2 -> running = false;
                    default -> System.out.println("Invalid Option (1 or 2 only)");
                }

            } catch (Exception e) {
                System.out.println("Invalid Option");

            }

        }
        cheeseList.add(new Cheese(name, extra));
        System.out.println(name + " added!");
        return cheeseList;
    }


    public List<Topping> selectRegularToppings() {
        List<Topping> choice = new ArrayList<>();


        return choice;
    }

    public List<Topping> selectPremiumToppings() {
        int input;
        List<Topping> choice = new ArrayList<>();
        boolean running = true;
        while (running) {
            try {
                System.out.println("""
                         Choose:\s
                        1)Meat
                        2)Cheese
                        0)Finished""");
                input = scanner.nextInt();
                scanner.nextLine();

                switch (input) {
                    case 1 -> {
                        choice.addAll(selectMeat());
                    }
                    case 2 -> choice.addAll(selectCheese());
                    case 0 -> running = false;
                    default -> System.out.println("Invalid input");
                }
            } catch (Exception e) {
                System.out.println("Invalid option");
            }


        }
        return choice;
    }


    public void checkOut()  {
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









