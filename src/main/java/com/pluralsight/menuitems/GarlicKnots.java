package com.pluralsight.menuitems;

import java.math.BigDecimal;

public class GarlicKnots implements MenuItem {
    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("1.50");
    }

    @Override
    public String getDetails() {
        return "Garlic Knots (one size)";
    }
}
