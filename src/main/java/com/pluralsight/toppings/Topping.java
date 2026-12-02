package com.pluralsight.toppings;

import java.math.BigDecimal;

public abstract class Topping {
    private String name;

    public String getName() {
        return name;
    }

    public Topping(String name) {
        this.name = name;
    }
    public abstract BigDecimal getPrice(String size);
}
