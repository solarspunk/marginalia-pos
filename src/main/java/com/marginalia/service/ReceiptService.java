package com.marginalia.service;
import com.marginalia.model.MenuItem;
import com.marginalia.model.Order;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;

public class ReceiptService {

    private static final String RECEIPTS_PATH = "src/main/resources/data/receipts/";
    private static final DateTimeFormatter FILE_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final DateTimeFormatter DISPLAY_FORMAT = DateTimeFormatter.ofPattern("MMMM d,yyyy  h:mm a");

    private final PricingService pricingService;

    public ReceiptService(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    public void saveReceipt(Order order, double tipAmount, String signature) {
        String fileName = RECEIPTS_PATH + order.getTimestamp().format(FILE_FORMAT) + ".txt";

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.print(buildReceipt(order, tipAmount, signature));
            System.out.println("Receipt successfully saved: " + fileName);
        } catch (IOException e) {
            System.out.println("Could not save receipt! " + e.getMessage());
        }
    }

    private String buildReceipt(Order order, double tipAmount, String signature) {
        StringBuilder sb = new StringBuilder();
        String divider = "------------------------------------------ ";

        sb.append(divider).append("\n");
        sb.append("         MARGINALIA CAFE         \n");

        sb.append(divider).append("\n");
        sb.append(order.getTimestamp().format(DISPLAY_FORMAT)).append("\n");
        sb.append(divider).append("\n\n");

        int i = 1;
        for (MenuItem item : order.getItems()) {
            sb.append(i++).append(". ").append(item.toString()).append("\n\n");
        }

        sb.append(divider).append("\n");
        sb.append(String.format("Subtotal: $%.2f%n", pricingService.getSubtotal(order)));
        sb.append(String.format("Tax: $%.2f%n", pricingService.getTax(order)));
        sb.append(String.format("Tip: $%.2f%n", tipAmount));
        sb.append(String.format("TOTAL: $%.2f%n", pricingService.getTotal(order) + tipAmount));
        sb.append(divider).append("\n");
        sb.append("Signed: ").append(signature).append("\n\n");
        sb.append(divider).append("\n");
        sb.append("      Thank you for your business!\n");
        sb.append("         Read more. Drink well.\n");
        sb.append(divider).append("\n");

        return sb.toString();
    }
}