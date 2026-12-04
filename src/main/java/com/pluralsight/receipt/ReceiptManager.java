package com.pluralsight.receipt;

import com.pluralsight.order.Order;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class ReceiptManager {
    private static final String RECEIPTS_FOLDER = "receipts";
    private static final DateTimeFormatter FILE_NAME_FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    /**
     * Saves the order receipt to receipts/yyyyMMdd-HHmmss.txt.
     *
     * @param order The completed order.
     */
    public static void saveReceipt(Order order) {
        Objects.requireNonNull(order, "Order cannot be null.");
        Path folderPath = Path.of(RECEIPTS_FOLDER);
        Path receiptPath = folderPath.resolve(
                LocalDateTime.now().format(FILE_NAME_FORMATTER) + ".txt");

        try {
            Files.createDirectories(folderPath);
            Files.writeString(receiptPath, order.getReceipt(), StandardCharsets.UTF_8);
            System.out.println("Receipt Saved: " + receiptPath);
        } catch (IOException e) {
            System.out.println("Error Saving Receipt: " + e.getMessage());
        }
    }
}