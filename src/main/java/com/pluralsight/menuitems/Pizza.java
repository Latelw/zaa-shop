package com.pluralsight.menuitems;

import com.pluralsight.toppings.PremiumTopping;
import com.pluralsight.toppings.Sauce;
import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Pizza implements MenuItem {
    private String crustType;
    private String pizzaSize;
    private List<Topping> toppings;
    private boolean stuffed;
    private Sauce sauce;


    public Pizza(String crustType, String pizzaSize) {
        this.crustType = crustType;
        this.pizzaSize = pizzaSize;
        this.stuffed = false;
        this.toppings = new ArrayList<>();
    }

    public void setCrustType(String crustType) {
        this.crustType = crustType;
    }

    public void setPizzaSize(String pizzaSize) {
        this.pizzaSize = pizzaSize;
    }

    public Sauce getSauce() {
        return sauce;
    }

    public void setSauce(Sauce sauce) {
        this.sauce = sauce;
    }


    public String getCrustType() {
        return crustType;
    }

    public String getPizzaSize() {
        return pizzaSize;
    }

    public String getToppings() {

        return toppings.stream().map(Topping:: getName).collect(Collectors.joining(", "));
    }

    public void setStuffed(boolean stuffed) {
        this.stuffed = stuffed;
    }

    public boolean isStuffed() {
        return stuffed;
    }
    public void addTopping(List<Topping> newToppings) {
        toppings.addAll(newToppings);

    }

    @Override
    public BigDecimal getPrice() {
      //Initializing one variable for base total and then add cost of the premium toppings. (HIGHLIGHT) initially tried to use two separate variables to calculate the pizza cost without toppimgs


        BigDecimal baseTotal = BigDecimal.ZERO;
      //Determine Pizza Size
        if (pizzaSize.equalsIgnoreCase("8\"")){
            baseTotal = baseTotal.add(new BigDecimal("8.50"));
        } else if (pizzaSize.equalsIgnoreCase("12\"")) {
            baseTotal = baseTotal.add(new BigDecimal("12.00"));

        } else if (pizzaSize.equalsIgnoreCase("16\"")) {
            baseTotal = baseTotal.add(new BigDecimal("16.50"));
        }
        for (Topping topping : toppings) {
            //If loop looks for premium toppings within list and calls getPrice method from the necessary class.
            //Adds to the total.
            if (topping instanceof PremiumTopping){
                baseTotal = baseTotal.add(topping.getPrice(getPizzaSize()));

            }
        }
        return baseTotal;
    }

    public String stuffedMessage() {
        String yes = "Y";
        String no = "N";
        if (isStuffed()) {
            return yes;
        } else {
            return no;
        }
    }

    @Override
    public String getDetails() {
        //getprice

        return getPizzaSize() + " PIZZA \n" +
                "-Crust: " + getCrustType() +
                "\n-Stuffed crust: " + stuffedMessage() +
                "\n-Sauce: " + sauce.getName() +
                "\n-Toppings: " + getToppings();
    }
}