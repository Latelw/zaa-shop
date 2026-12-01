package com.pluralsight.toppings;

import java.math.BigDecimal;

public abstract class PremiumTopping extends Topping {
    private boolean extra;

    public PremiumTopping(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    public boolean isExtra() {
        return extra;
    }

    @Override
    public abstract BigDecimal getPrice(String size);
}


