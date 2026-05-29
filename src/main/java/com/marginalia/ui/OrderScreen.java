package com.marginalia.ui;

import com.marginalia.model.MenuItem;
import com.marginalia.model.Order;
import com.marginalia.service.MenuService;
import com.marginalia.service.OrderService;
import com.marginalia.service.PricingService;
import com.marginalia.service.ReceiptService;

import java.util.List;
import java.util.Scanner;

public class OrderScreen {

    private final Scanner scanner;
    private final MenuService menuService;
    private final OrderService orderService;
    private final PricingService pricingService;
    private final ReceiptService receiptService;

    public OrderScreen(Scanner scanner, MenuService menuService, OrderService orderService,
                       PricingService pricingService, ReceiptService receiptService) {
        this.scanner = scanner;
        this.menuService = menuService;
        this.orderService = orderService;
        this.pricingService = pricingService;
        this.receiptService = receiptService;
    }

    public void print() {
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("Please select an option:");
            System.out.println();
            System.out.println("1. Add Coffee Drink");
            System.out.println("2. Add Pastry");
            System.out.println("3. Add Tea");
            System.out.println("4. Checkout");
            System.out.println("5. Cancel Order");
            System.out.println("0. Exit");
            System.out.println();

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid selection. Please choose again. ");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    new AddCoffeeScreen(scanner, menuService, orderService).print();
                    if (showPostAddMenu()) running = false;
                }
                case 2 -> {
                    new AddPastryScreen(scanner, menuService, orderService).print();
                    if (showPostAddMenu()) running = false;
                }
                case 3 -> {
                    new AddTeaScreen(scanner, menuService, orderService).print();
                    if (showPostAddMenu()) running = false;
                }
                case 4 -> {
                    new CheckoutScreen(scanner, orderService, pricingService, receiptService, menuService).print();
                    running = false;
                }
                case 5 -> {
                    orderService.cancelOrder();
                    orderService.startNewOrder();
                    System.out.println("Order cancelled.");
                }
                case 0-> {
                    running = false;
                    System.out.println("Thank you for visiting Marginalia Cafe. Please come again! :)");
                }
                default -> System.out.println("Invalid selection. Please choose again. ");
            }
        }
    }

    private boolean showPostAddMenu() {
        System.out.println();
        printOrderSummary();
        System.out.println();
        System.out.println("What would you like to do? ");
        System.out.println("1. Cancel (restarts order)");
        System.out.println("2. Edit order ");
        System.out.println("3. Continue to checkout ");

        while (true) {
            System.out.print("Enter choice: ");
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1 -> { return false; }
                    case 2 -> { editOrder(); return showPostAddMenu(); }
                    case 3 -> {
                        new CheckoutScreen(scanner, orderService, pricingService, receiptService, menuService).print();
                        return true;
                    }
                    default -> System.out.println("Please enter 1, 2, or 3.");
                }
            } catch (NumberFormatException ignored) {
                System.out.println("Please enter 1, 2, or 3.");
            }
        }
    }

    private void printOrderSummary() {
        Order order = orderService.getCurrentOrder();
        List<MenuItem> items = order.getItems();
        System.out.println("Current order: ");
        if (items.isEmpty()) {
            System.out.println("  (no items)");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.printf("  %d. %s — $%.2f%n", i + 1,
                        items.get(i).getName(), items.get(i).calculatePrice());
            }
            System.out.printf("  Running total: $%.2f%n", order.getTotal());
        }
    }

    private void editOrder() {
        Order order = orderService.getCurrentOrder();
        List<MenuItem> items = order.getItems();

        System.out.println();
        System.out.println("What would you like to edit? ");
        System.out.println(" 1. Add Coffee");
        System.out.println(" 2. Add Tea");
        System.out.println(" 3. Add Pastry");
        System.out.println();
        System.out.println("Remove any items: ");
        for (int i = 0; i < items.size(); i++) {
            System.out.printf("  %d. %s%n", i + 4, items.get(i).getName());
        }
        System.out.println(" 0. Back");

        int choice;
        while (true) {
            System.out.print("Enter item number: ");
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= 0 && choice <= items.size() + 3) break;
            } catch (NumberFormatException ignored) {}
            System.out.println("Please enter a valid item number.");
        }

        if (choice == 0) return;

        if (choice == 1) {
            new AddCoffeeScreen(scanner, menuService, orderService).print();
            return;
        }
        if (choice == 2) {
            new AddTeaScreen(scanner, menuService, orderService).print();
            return;
        }
        if (choice == 3) {
            new AddPastryScreen(scanner, menuService, orderService).print();
            return;
        }

        int itemIndex = choice - 4;
        System.out.println();
        System.out.println("Editing: " + items.get(itemIndex).getName());
        System.out.println("1. Remove from order");
        System.out.println("0. Back");

        System.out.print("Enter number: ");
        try {
            int editChoice = Integer.parseInt(scanner.nextLine().trim());
            if (editChoice == 1) {
                order.removeItem(itemIndex);
                System.out.println("Item has been removed.");
            }
        } catch (NumberFormatException ignored) {}
    }
}