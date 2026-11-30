package com.pluralsight;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza implements MenuItem{
    private String crustType;
    private String pizzaSize;
    private List<Topping> topping;
    private boolean stuffed;

    public Pizza(String crustType, String pizzaSize, boolean stuffed) {
        this.crustType = crustType;
        this.pizzaSize = pizzaSize;
        this.stuffed = stuffed;
        this.topping = new ArrayList<>();
    }

    public String getCrustType() {
        return crustType;
    }

    public String getPizzaSize() {
        return pizzaSize;
    }

    public List<Topping> getTopping() {
        return topping;
    }

    public void setStuffed(boolean stuffed) {
        this.stuffed = stuffed;
    }

    public boolean isStuffed() {
        return stuffed;
    }
    public void addTopping(Topping topping1) {
        topping.add(topping1);
    }

    @Override
    public BigDecimal getPrice() {
        return null;
    }

    @Override
    public String getDetail() {
        return "";
    }
}
