package com.pluralsight.menuitems;

import java.math.BigDecimal;

public class Drink implements MenuItem {
    private String size;
    private String flavor;

    public Drink(String flavor, String size) {
        this.flavor = flavor;
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public String getSize() {
        return size;
    }

    @Override
    public BigDecimal getPrice() {
        BigDecimal price = BigDecimal.ZERO;

        if (size.equalsIgnoreCase("S")) {
            price = price.add(new BigDecimal("2.00"));
        } else if (size.equalsIgnoreCase("M")) {
            price = price.add(new BigDecimal("2.50"));
        } else if (size.equalsIgnoreCase("L")) {
            price = price.add(new BigDecimal("3.00"));
        }
        return price;
    }

    @Override
    public String getDetails() {
        return "Drink\n" +
                "-Size: " + getSize() +
                "\n" + getFlavor();
    }
}
