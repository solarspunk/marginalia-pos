package com.marginalia.ui;

import com.marginalia.model.Tea;
import com.marginalia.model.enums.TeaType;
import com.marginalia.service.MenuService;
import com.marginalia.service.OrderService;

import java.util.List;
import java.util.Scanner;

public class AddTeaScreen {

    private final Scanner scanner;
    private final MenuService menuService;
    private final OrderService orderService;

    public AddTeaScreen(Scanner scanner, MenuService menuService, OrderService orderService) {
        this.scanner = scanner;
        this.menuService = menuService;
        this.orderService = orderService;
    }

    public void print() {
        System.out.println();
        System.out.println("Available Teas:");
        System.out.println();

        List<String> flavors = menuService.getAvailableTeaFlavors();

        for (int i = 0; i < flavors.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + flavors.get(i));
        }

        System.out.println();

        int flavorChoice;
        while (true) {
            System.out.print("Select a tea (enter number): ");
            try {
                flavorChoice = Integer.parseInt(scanner.nextLine().trim());
                if (flavorChoice >= 1 && flavorChoice <= flavors.size()) break;
            } catch (NumberFormatException ignored) {}
            System.out.println("Please enter a number between 1 and " + flavors.size() + ".");
        }

        String selectedFlavor = flavors.get(flavorChoice - 1);

        System.out.println();
        System.out.println("Select vessel:");
        System.out.println(" 1. Cup     (8oz)   — $3.50");
        System.out.println(" 2. Mug     (16oz)  — $4.50");
        System.out.println(" 3. Teapot  (32oz)  — $12.00  [refillable, comes with tea leaves]");

        int typeChoice;
        while (true) {
            System.out.print("Enter number: ");
            try {
                typeChoice = Integer.parseInt(scanner.nextLine().trim());
                if (typeChoice >= 1 && typeChoice <= 3) break;
            } catch (NumberFormatException ignored) {}
            System.out.println("Please enter 1, 2, or 3.");
        }

        TeaType teaType = TeaType.values()[typeChoice - 1];
        Tea tea = new Tea(teaType, selectedFlavor);

        orderService.addItem(tea);
        System.out.println();
        System.out.println("Added: " + tea.getFlavor() + " (" + teaType + ")");
        System.out.printf("Item total: $%.2f%n", tea.calculatePrice());
    }
}