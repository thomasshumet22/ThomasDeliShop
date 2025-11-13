package com.pluralsight.util;

import com.pluralsight.models.Order;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.File;

public class ReceiptWriter {

    public static void saveReceipt(Order order) {
        String folder = "src/resources/receipts";
        new File(folder).mkdirs();

        LocalDateTime now = LocalDateTime.now();


        String filename = folder + "/" + now.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".txt";


        String headerTime = now.format(DateTimeFormatter.ofPattern("EEEE, MMM d, yyyy  HH:mm"));

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("ORDER SUMMARY\n");
            writer.write("Date: " + headerTime + "\n");
            writer.write("-------------------------\n");
            writer.write(order.getOrderSummary());   // your existing summary (includes TOTAL)
            System.out.println("✅ Receipt saved to: " + filename);
        } catch (IOException e) {
            System.out.println("❌ Error writing receipt: " + e.getMessage());
        }
    }


    private static String generateTimestamp() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        return now.format(formatter);
    }
}
