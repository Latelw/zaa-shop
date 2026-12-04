package com.pluralsight.builder;

import com.pluralsight.menuitems.Pizza;
import com.pluralsight.toppings.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PizzaBuilder {

    private Scanner scanner;

    public PizzaBuilder(Scanner scanner) {
        this.scanner = scanner;
    }

    //Moved to separate class for readability.
    public Pizza buildPizza() {

        Pizza newPizza = new Pizza(selectPizzaCrust(), selectPizzaSize());

        newPizza.setSauce(selectSauce());

        boolean running = true;

        while (running) {
            try {
                System.out.println("Would you like to add toppings?");
                System.out.println("1) Y\n2) N");

                int input = scanner.nextInt();
                scanner.nextLine();

                switch (input) {
                    case 1 -> newPizza.addTopping(selectTopping());

                    case 2 -> {
                        System.out.println(newPizza.getDetails());
                        System.out.println("\n================ $" +
                                newPizza.getPrice() +
                                " added to your order. ================");

                        running = false;
                    }

                    default -> System.out.println("Invalid option (1 and 2 only)");
                }

            } catch (Exception e) {
                System.out.println("Invalid option");
                scanner.nextLine();
            }
        }

        return newPizza;
    }

    public String selectPizzaCrust() {

        String crust = "";

        boolean running = true;

        while (running) {
            try {
                System.out.println("Select a crust type:");
                System.out.println("1) Regular");
                System.out.println("2) Thin Crust");
                System.out.println("3) Thick Crust");
                System.out.println("4) Cauliflower");

                int input = scanner.nextInt();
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
                scanner.nextLine();
            }
        }

        return crust;
    }


    public String selectPizzaSize() {

        boolean running = true;
        String size = "";

        while (running) {
            try {
                System.out.println("Choose a Size:");
                System.out.println("1) Small (8\")");
                System.out.println("2) Medium (12\")");
                System.out.println("3) Large (16\")");

                int input = scanner.nextInt();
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
                scanner.nextLine();
            }
        }

        return size;
    }


    public Sauce selectSauce() {

        String sauce = "";
        boolean running = true;

        while (running) {
            try {
                System.out.println("===== Sauces =====");
                System.out.println("Select a sauce:");
                System.out.println("1) Marinara");
                System.out.println("2) Alfredo");
                System.out.println("3) Pesto");
                System.out.println("4) BBQ");
                System.out.println("5) Buffalo");
                System.out.println("6) Olive Oil");

                int choice = scanner.nextInt();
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
                    default -> System.out.println("It's not Zaa without the sauce, try again.");
                }

            } catch (Exception e) {
                System.out.println("Invalid option");
                scanner.nextLine();
            }
        }

        return new Sauce(sauce);
    }

    public List<Topping> selectTopping() {

        boolean running = true;
        List<Topping> toppings = new ArrayList<>();

        while (running) {
            try {
                System.out.println("Select from the following:");
                System.out.println("1) Regular Toppings");
                System.out.println("2) Premium Toppings ($$$)");
                System.out.println("0) Finished");

                int input = scanner.nextInt();
                scanner.nextLine();

                switch (input) {
                    case 1 -> toppings.addAll(selectRegularToppings());
                    case 2 -> toppings.addAll(selectPremiumToppings());
                    case 0 -> running = false;
                    default -> System.out.println("Invalid input");
                }

            } catch (Exception e) {
                System.out.println("Invalid input");
                scanner.nextLine();
            }
        }

        return toppings;
    }


    public List<Topping> selectRegularToppings() {
        RegularTopping onions = new RegularTopping("Onion");
        RegularTopping mushrooms = new RegularTopping("Mushroom");
        RegularTopping bellPeppers = new RegularTopping("Bell Peppers");
        RegularTopping olives = new RegularTopping("Olives");
        RegularTopping tomatoes = new RegularTopping("Tomatoes");
        RegularTopping spinach = new RegularTopping("Spinach");
        RegularTopping basil = new RegularTopping("Basil");
        RegularTopping pineapples = new RegularTopping("Pineapples");
        RegularTopping anchovies = new RegularTopping("Anchovies");

        List<Topping> choice = new ArrayList<>();
        int input;
        boolean running = true;
        while (running) {
            System.out.println("Choose from the following: ");
            System.out.println("1) Onions");
            System.out.println("2) Mushrooms");
            System.out.println("3) Bell Peppers");
            System.out.println("4) Olives");
            System.out.println("5) Tomatoes");
            System.out.println("6) Spinach");
            System.out.println("7) Basil");
            System.out.println("8) Pineapple");
            System.out.println("9) Anchovies");
            System.out.println("0) Finished");
            input = scanner.nextInt();
            scanner.nextLine();

            switch (input) {
                case 1 -> choice.add(onions);
                case 2 -> choice.add(mushrooms);
                case 3 -> choice.add(bellPeppers);
                case 4 -> choice.add(olives);
                case 5 -> choice.add(tomatoes);
                case 6 -> choice.add(spinach);
                case 7 -> choice.add(basil);
                case 8 -> choice.add(pineapples);
                case 9 -> choice.add(anchovies);
                case 0 -> running = false;
                default -> System.out.println("Press 0 to finish.");
            }
        }


        return choice;
    }


    public List<Topping> selectPremiumToppings() {

        int input;
        List<Topping> choice = new ArrayList<>();
        boolean running = true;

        while (running) {
            try {
                System.out.println("""
                        Choose:
                        1) Meat
                        2) Cheese
                        0) Finished
                        """);

                input = scanner.nextInt();
                scanner.nextLine();

                switch (input) {
                    case 1 -> choice.addAll(selectMeat());
                    case 2 -> choice.addAll(selectCheese());
                    case 0 -> running = false;
                    default -> System.out.println("Invalid input");
                }

            } catch (Exception e) {
                System.out.println("Invalid option");
                scanner.nextLine();
            }
        }

        return choice;
    }
    //Adding meat to the pizza

    public List<Meat> selectMeat() {

        List<Meat> meats = new ArrayList<>();
        boolean running = true;

        while (running) {
            try {
                System.out.println("\n===== Meats =====\n");
                System.out.println("Select the topping you would like to add:");
                System.out.printf("%-18s %-10s %-15s %-10s%n","Pizza Size", "8\"", "12\"", "16\"\n");
                System.out.printf("%-18s %-10s %-15s %-10s%n", "Price", "+$1.00", "+$2.00", "+$3.00\n");

                System.out.println("1) Pepperoni");
                System.out.println("2) Sausage");
                System.out.println("3) Ham");
                System.out.println("4) Bacon");
                System.out.println("5) Chicken");
                System.out.println("6) Meatball");
                System.out.println("0) Finished");

                int choice = scanner.nextInt();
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

            } catch (Exception e) {
                System.out.println("Invalid option");
                scanner.nextLine();
            }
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

        while (running) {
            try {
                System.out.println("Would you like to add extra (2x) " + name + "?");

                System.out.printf("%-18s %-10s %-15s %-10s%n","Pizza Size", "|8\"", "|12\"", "|16\"\n");
                System.out.printf("%-18s %-10s %-15s %-10s%n","Additional Cost", "|+$0.50", "|+$1.00", "|+$1.50");
                System.out.println();
                System.out.println("1) Y\n2) N");

                int choice = scanner.nextInt();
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
                System.out.println("Invalid option");
                scanner.nextLine();
            }
        }

        meats.add(new Meat(name, extra));
        System.out.println(name + " added!");
    }


    public List<Cheese> selectCheese() {

        List<Cheese> cheese = new ArrayList<>();
        boolean running = true;

        while (running) {
            try {
                System.out.println("===== Cheeses =====");
                System.out.println("Select the topping you would like to add (See Pricing below):");
                System.out.printf("%-18s %-10s %-15s %-10s%n","Pizza Size", "8\"", "12\"", "16\"\n");
                System.out.printf("%-18s %-10s %-15s %-10s%n","Additional Cost", "+$0.75", "+$1.50", "+$2.25\n");

                System.out.println("1) Mozzarella");
                System.out.println("2) Parmesan");
                System.out.println("3) Ricotta");
                System.out.println("4) Goat Cheese");
                System.out.println("5) Feta");
                System.out.println("0) Finished");

                int choice = scanner.nextInt();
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
                System.out.println("Invalid option");
                scanner.nextLine();
            }
        }

        return cheese;
    }

    public List<Cheese> createCheese(List<Cheese> cheeseList, String name) {

        for (Cheese cheese : cheeseList) {
            if (cheese.getName().equalsIgnoreCase(name)) {
                System.out.println("Topping already selected.");
                return cheeseList;
            }
        }

        boolean running = true;
        boolean extra = false;

        while (running) {
            try {
                System.out.println("Would you like to add extra (2x) " + name + "?");

                System.out.printf("%-18s %-10s %-15s %-10s%n", "Pizza Size", "|8\"", "|12\"", "|16\"\n");
                System.out.printf("%-18s %-10s %-15s %-10s%n", "Additional Cost", "|+$0.30", "|+$0.60", "|+$0.90\n");

                System.out.println();
                System.out.println("1) Y\n2) N");

                int choice = scanner.nextInt();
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
                System.out.println("Invalid option");
                scanner.nextLine();
            }
        }

        cheeseList.add(new Cheese(name, extra));
        System.out.println(name + " added!");

        return cheeseList;
    }
}


