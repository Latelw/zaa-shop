package com.pluralsight;

import java.math.BigDecimal;

public class Drink implements MenuItem{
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
        return null;
    }

    @Override
    public String getDetail() {
        return "";
    }
}
