package com.pluralsight.receiptmanager;

import com.pluralsight.menuitems.MenuItem;
import com.pluralsight.pos.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.RoundingMode;
import java.text.DateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;

public class ReceiptWriter {
    private Order order;
    private static final String DATE_PATTERN = "yyyyMMdd";
    private static final String TIME_PATTERN = "HHmmss";
    private static final String DATETIME_PATTERN = DATE_PATTERN + "-" + TIME_PATTERN;


    public ReceiptWriter(Order order) {
        this.order = order;
    }

    public void saveReceipt(){
        String name = "receipts/" + LocalDateTime.now()
                .format(DateTimeFormatter
                        .ofPattern(DATETIME_PATTERN)) + ".txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(name))) {
            writer.write(writeReceipt());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    public String writeReceipt() {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("============================\n");
        stringBuilder.append("          ZAAShop\n");
        stringBuilder.append("       Order Receipt\n");
        stringBuilder.append("============================\n\n");


        stringBuilder.append(LocalDateTime.now().format(DateTimeFormatter.ofPattern(DATETIME_PATTERN)));
        stringBuilder.append("\n");

        for (MenuItem item : order.getList()) {
            stringBuilder.append(item.getPrice()
                            .setScale(2, RoundingMode.HALF_UP))
                    .append("\n").append(" - ");

            stringBuilder.append(item.getDetails()).append("\n");
        }
        stringBuilder.append("============================");
        stringBuilder.append("Total: $").append(order.getTotal()
                .setScale(2, RoundingMode.HALF_UP));
        stringBuilder.append("============================");
        return stringBuilder.toString();
    }
}
