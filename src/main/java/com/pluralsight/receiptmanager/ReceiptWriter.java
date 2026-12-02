package com.pluralsight.receiptmanager;

import com.pluralsight.menuitems.MenuItem;
import com.pluralsight.pos.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.RoundingMode;
import java.time.LocalDateTime;

public class ReceiptWriter {
    private Order order;

    public ReceiptWriter(Order order) {
        this.order = order;
    }

    public void saveReceipt() throws IOException {
      File receipt = new File("receipt.txt");
        BufferedWriter writer = new BufferedWriter(new FileWriter(receipt));

        writer.write(writeReceipt());
    }
    public String writeReceipt() {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("============================\n");
        stringBuilder.append("          ZAAShop\n");
        stringBuilder.append("       Order Receipt\n");
        stringBuilder.append("============================\n\n");

        stringBuilder.append(LocalDateTime.now());

        for (MenuItem item : order.getList()) {
            stringBuilder.append(" - $").append(item.getPrice()
                            .setScale(2, RoundingMode.HALF_UP))
                    .append("\n");

                    stringBuilder.append(item.getDetails()).append("\n");
        }
        stringBuilder.append("============================");
        stringBuilder.append("Total: $").append(order.getTotal()
                .setScale(2, RoundingMode.HALF_UP));
        stringBuilder.append("============================");
            return stringBuilder.toString();
    }
}
