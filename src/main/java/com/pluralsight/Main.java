package com.pluralsight;

import com.pluralsight.pos.UserInterface;
import com.pluralsight.receiptmanager.ReceiptWriter;

import java.io.BufferedWriter;

public class Main {
    public static void main(String[] args) {
        UserInterface userInterface = new UserInterface();
        //
        userInterface.displayHome();
        ReceiptWriter writer = new ReceiptWriter(userInterface.displayOrder());
        System.out.println(writer.writeReceipt());

    }
}
