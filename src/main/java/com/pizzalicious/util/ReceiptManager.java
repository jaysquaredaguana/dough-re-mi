package com.pizzalicious.util;

import com.pizzalicious.models.Order;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Handles saving order receipts to the receipts/ directory using BufferedWriter.
 */
public class ReceiptManager {
    // required folder directory
    private static final String RECEIPTS_DIR = "receipts";
    // force required timestamp formant
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    public void saveReceipt(Order order) {
        // Create the receipts directory when it does not exist
        File dir = new File(RECEIPTS_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        // Write receipt text to receipts/yyyyMMdd-HHmmss.txt
        String fileName = LocalDateTime.now().format(FORMATTER) + ".txt";
        File receiptFile = new File(dir, fileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(receiptFile))) {
            writer.write(order.getReceiptText());
            System.out.println("Receipt saved to: " + receiptFile.getPath());
        } catch (IOException e) {
            // report file system failures
            System.err.println("Error saving receipt: " + e.getMessage());
        }
    }
}
