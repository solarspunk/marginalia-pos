package com.marginalia.ui;
import com.marginalia.model.Pastry;
import com.marginalia.service.MenuService;
import com.marginalia.service.OrderService;

import java.util.List;
import java.util.Scanner;

public class AddPastryScreen {

    private final Scanner scanner;
    private final MenuService menuService;
    private final OrderService orderService;

    public AddPastryScreen(Scanner scanner, MenuService menuService, OrderService orderService) {
        this.scanner = scanner;
        this.menuService = menuService;
        this.orderService = orderService;
    }

    public void print() {
        System.out.println();
        System.out.println("Available Pastries: ");
        System.out.println();

        List<Pastry> pastries = menuService.getAvailablePastries();

        for (int i = 0; i < pastries.size(); i++) {
            System.out.printf("  %d. %-26s $%.2f%s%n",
                    i + 1,
                    pastries.get(i).getName(),
                    pastries.get(i).calculatePrice(),
                    pastries.get(i).isSeasonal() ? "  [Seasonal]" : "");
        }

        System.out.println();

        int choice;
        while (true) {
            System.out.print("Select a pastry (enter number): ");
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= 1 && choice <= pastries.size()) break;
            } catch (NumberFormatException ignored) {}
            System.out.println("Please enter a number between 1 and " + pastries.size() + ".");
        }

        Pastry selected = pastries.get(choice - 1);

        System.out.print("Warmed? (y/n): ");
        String warmed = scanner.nextLine().trim().toLowerCase();
        selected.setWarmed(warmed.equals("y") || warmed.equals("yes"));

        orderService.addItem(selected);
        System.out.println();
        System.out.println("Added: " + selected.getName() + (selected.isWarmed() ? " [Warmed]" : ""));
        System.out.printf("Item total: $%.2f%n", selected.calculatePrice());
    }
}