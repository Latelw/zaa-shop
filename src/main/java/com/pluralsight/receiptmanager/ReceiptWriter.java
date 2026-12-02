package com.pluralsight.receiptmanager;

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
        BufferedWriter writer = new BufferedWriter(new FileWriter(receipt, true));

        writer.write(order.getList().toString());


    }
}
