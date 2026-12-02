package com.pluralsight.receiptmanager;

import com.pluralsight.menuitems.MenuItem;
import com.pluralsight.pos.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ReceiptWriter {
    private Order order;

    public ReceiptWriter(Order order) {
        this.order = order;
    }

    public void saveReceipt() throws IOException {
      File receipt = new File("receipt.txt");
        BufferedWriter writer = new BufferedWriter(new FileWriter(receipt));

        for (MenuItem item : order.getList()) {
            writer.write(item.getDetails());
            writer.newLine();
        }

        /*
        writer.write(order.getList().toString());
        writer.newLine();
        */


    }
    public String writeReceipt() {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("============================\n");
        stringBuilder.append("          ZAAShop\n");
        stringBuilder.append("       Order Receipt\n");
        stringBuilder.append("============================\n\n");

        for (MenuItem item : order.getList()) {
            stringBuilder.append(" - $").append(item.getPrice())
                    .append("\n");

                    stringBuilder.append(item.getDetails()).append("\n");
        }
            return stringBuilder.toString();
    }
}
