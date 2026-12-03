package com.pluralsight;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Responsible for creating and saving order receipts.
public class ReceiptManager {

    // All receipts are stored inside this folder.
    private static final Path RECEIPT_FOLDER =
            Path.of("receipts");

    // Saves the completed order to a text file.
    public static String saveReceipt(Order order)
            throws IOException {

        // Create the receipts folder if it does not exist.
        Files.createDirectories(RECEIPT_FOLDER);

        // Format the date and time as required by the assignment.
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName =
                LocalDateTime.now().format(formatter) + ".txt";

        // Build the full file path.
        Path receiptPath = RECEIPT_FOLDER.resolve(fileName);

        // Save the order details into the receipt file.
        // CREATE_NEW prevents an existing receipt from being overwritten.
        Files.writeString(
                receiptPath,
                order.createReceipt(),
                java.nio.file.StandardOpenOption.CREATE_NEW
        );

        // Return the saved receipt location.
        return receiptPath.toString();
    }
}
