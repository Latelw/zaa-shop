package com.pluralsight.pos;

import com.pluralsight.menuitems.MenuItem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<MenuItem> items;

    public Order() {
        this.items = new ArrayList<>();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (MenuItem item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }
    public List<MenuItem> getList () {
        return items;
    }
    public void addItem(MenuItem item){
        items.add(item);
    }
    public void removeItem(MenuItem item) {
            items.remove(item);
    }

}
