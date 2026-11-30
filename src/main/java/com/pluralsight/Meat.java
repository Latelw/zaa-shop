package com.pluralsight;

import java.math.BigDecimal;

public class Meat extends PremiumTopping{
    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(String size) {
        return null;
    }
}
