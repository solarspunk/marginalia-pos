package com.marginalia.ui;

import com.marginalia.model.MenuItem;
import com.marginalia.model.Order;
import com.marginalia.model.Pastry;
import com.marginalia.service.MenuService;
import com.marginalia.service.OrderService;
import com.marginalia.service.PricingService;
import com.marginalia.service.ReceiptService;

import java.util.List;
import java.util.Scanner;

public class CheckoutScreen {

    private final Scanner scanner;
    private final OrderService orderService;
    private final PricingService pricingService;
    private final ReceiptService receiptService;
    private final MenuService menuService;

    public CheckoutScreen(Scanner scanner, OrderService orderService,
                          PricingService pricingService, ReceiptService receiptService,
                          MenuService menuService) {
        this.scanner = scanner;
        this.orderService = orderService;
        this.pricingService = pricingService;
        this.receiptService = receiptService;
        this.menuService = menuService;
    }

    public void print() {
        Order order = orderService.getCurrentOrder();

        System.out.println();
        System.out.println("======================================");
        System.out.println("              CHECKOUT");
        System.out.println("======================================");
        System.out.println();

        List<MenuItem> items = order.getItems();
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i).toString());
            System.out.println();
        }

        System.out.println("--------------------------------------");
        System.out.printf("Subtotal:    $%.2f%n", pricingService.getSubtotal(order));
        System.out.printf("Tax:         $%.2f%n", pricingService.getTax(order));
        System.out.printf("Total:       $%.2f%n", pricingService.getTotal(order));

        offerPastryOfTheDay(order);

        double tipAmount = selectTip(order);
        String signature = promptSignature();
        double finalTotal = pricingService.getTotal(order) + tipAmount;

        System.out.println();
        System.out.println("--------------------------------------");
        System.out.printf("Tip:         $%.2f%n", tipAmount);
        System.out.printf("FINAL TOTAL: $%.2f%n", finalTotal);
        System.out.println("--------------------------------------");

        System.out.println();
        System.out.print("Confirm order? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("y") || confirm.equals("yes")) {
            receiptService.saveReceipt(order, tipAmount, signature);
            orderService.cancelOrder();
            System.out.println();
            System.out.println("======================================");
            System.out.println("     Thank you for your business!");
            System.out.println("        Read more. Drink well.");
            System.out.println("======================================");
        } else {
            orderService.cancelOrder();
            System.out.println("Order cancelled. ");
        }
    }

    private void offerPastryOfTheDay(Order order) {
        Pastry pastryOfTheDay = menuService.getPastryOfTheDay();
        if (pastryOfTheDay == null) return;

        System.out.println();
        System.out.printf("Pastry of the Day: %s — $%.2f%n",
                pastryOfTheDay.getName(), pastryOfTheDay.calculatePrice());
        System.out.print("Would you like to add it? (y/n): ");
        String input = scanner.nextLine().trim().toLowerCase();

        if (input.equals("y") || input.equals("yes")) {
            System.out.print("Warmed? (y/n): ");
            String warmed = scanner.nextLine().trim().toLowerCase();
            pastryOfTheDay.setWarmed(warmed.equals("y") || warmed.equals("yes"));
            orderService.addItem(pastryOfTheDay);
            System.out.println("Added: " + pastryOfTheDay.getName());
            System.out.println();
            System.out.printf("Updated subtotal: $%.2f%n", pricingService.getSubtotal(order));
            System.out.printf("Updated tax:      $%.2f%n", pricingService.getTax(order));
            System.out.printf("Updated total:    $%.2f%n", pricingService.getTotal(order));
        }
    }

    private double selectTip(Order order) {
        System.out.println();
        System.out.println("Select tip:");

        System.out.printf (" 1. 15%%      — $%.2f%n", pricingService.calculateTipAmount(order, 0.15));
        System.out.printf (" 2. 25%%      — $%.2f%n", pricingService.calculateTipAmount(order, 0.25));
        System.out.printf (" 3. 35%%      — $%.2f%n", pricingService.calculateTipAmount(order, 0.35));
        System.out.println(" 4. Custom amount");
        System.out.printf (" 5. No tip   (0%%)%n");

        while (true) {
            System.out.print("Enter number: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1 -> { return 0.00; }
                    case 2 -> { return pricingService.calculateTipAmount(order, 0.15); }
                    case 3 -> { return pricingService.calculateTipAmount(order, 0.25); }
                    case 4 -> { return pricingService.calculateTipAmount(order, 0.35); }
                    case 5 -> {
                        System.out.print("Enter custom tip amount: $");
                        try {
                            double custom = Double.parseDouble(scanner.nextLine().trim());
                            if (custom >= 0) return custom;
                        } catch (NumberFormatException ignored) {}
                        System.out.println("Please enter a valid amount.");
                    }
                    default -> System.out.println("Please enter an option 1 through 5.");
                }
            } catch (NumberFormatException ignored) {
                System.out.println("Please enter an option 1 through 5.");
            }
        }
    }
    private String promptSignature() {
        System.out.println();
        System.out.println("  Please sign here: ");
        System.out.println();
        System.out.println(" . . . . . . . . . . . . . . . . . . . . .");
        System.out.print("  Name: ");
        return scanner.nextLine().trim();
    }
}