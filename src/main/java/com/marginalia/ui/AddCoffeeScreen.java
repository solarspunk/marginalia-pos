package com.marginalia.ui;
import com.marginalia.model.Addon;
import com.marginalia.model.Coffee;
import com.marginalia.model.CoffeeOption;
import com.marginalia.model.enums.Size;
import com.marginalia.model.enums.Temperature;
import com.marginalia.service.MenuService;
import com.marginalia.service.OrderService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AddCoffeeScreen {

    private final Scanner scanner;
    private final MenuService menuService;
    private final OrderService orderService;

    public AddCoffeeScreen(Scanner scanner, MenuService menuService, OrderService orderService) {
        this.scanner = scanner;
        this.menuService = menuService;
        this.orderService = orderService;
    }

    public void print() {
        System.out.println();
        System.out.println("Available Coffee Drinks:");
        System.out.println();

        List<CoffeeOption> options = menuService.getAvailableCoffeeOptions();

        for (int i = 0; i < options.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + options.get(i).getDisplayName());
        }

        System.out.println();
        int choice = promptInt("Select a drink ", 1, options.size());
        CoffeeOption selected = options.get(choice - 1);
        System.out.println("You selected: " + selected.getDisplayName());

        Size size;
        if (selected.isOneSize()) {
            size = Size.SMALL;
            System.out.println("(Selected drink is available only in size small.)");
        } else {
            size = selectSize();
        }
        boolean caffeinated = selectCaffeination();

        List<Addon> selectedAddons = new ArrayList<>();
        System.out.println();
        System.out.print("Would you like to customize your drink? (y/n): ");
        String input = scanner.nextLine().trim().toLowerCase();
        if (input.equals("y") || input.equals("yes")) {
            selectedAddons = selectAddons();
        }

        Temperature temperature = selectTemperature();

        Coffee coffee = new Coffee(selected, size, temperature, caffeinated);
        for (Addon addon : selectedAddons) {
            coffee.addAddon(addon);
        }

        orderService.addItem(coffee);
        System.out.println();
        System.out.println("Added to your order: " + coffee.getCoffeeOption().getDisplayName());
        System.out.printf("Item total: $%.2f%n", coffee.calculatePrice());
    }

    private Size selectSize() {
        System.out.println();
        System.out.println("Select size:");
        System.out.println(" 1. Small  (12oz)");
        System.out.println(" 2. Medium (16oz)");
        System.out.println(" 3. Large  (20oz)");
        int choice = promptInt("Enter number", 1, 3);
        return Size.values()[choice - 1];
    }

    private boolean selectCaffeination() {
        System.out.println();
        System.out.println("Caffeination: ");
        System.out.println(" 1. Regular");
        System.out.println(" 2. Decaf (+$0.50)");
        int choice = promptInt("Enter number", 1, 2);
        return choice == 1;
    }

    private List<Addon> selectAddons() {
        List<Addon> selected = new ArrayList<>();

        List<Addon> regularAddons = menuService.getAvailableRegularAddons();
        System.out.println();
        System.out.println("Syrups & Flavorings (free, select one):");
        for (int i = 0; i < regularAddons.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + regularAddons.get(i).getName());
        }
        System.out.println(" 0. Skip");
        int syrupChoice = promptInt("Select syrup", 0, regularAddons.size());
        if (syrupChoice > 0) {
            selected.add(regularAddons.get(syrupChoice - 1));
            System.out.println("Added: " + regularAddons.get(syrupChoice - 1).getName());
        }

        List<Addon> premiumAddons = menuService.getAvailablePremiumAddons();
        System.out.println();
        System.out.println("Premium Add-ons (+$0.80 each):");
        for (int i = 0; i < premiumAddons.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + premiumAddons.get(i).getName());
        }
        System.out.println(" 0. Done");

        while (true) {
            int premiumChoice = promptInt("Add premium addon", 0, premiumAddons.size());
            if (premiumChoice == 0) break;
            Addon addon = premiumAddons.get(premiumChoice - 1);
            selected.add(addon);
            System.out.println("Added: " + addon.getName());
        }

        return selected;
    }

    private Temperature selectTemperature() {
        System.out.println();
        System.out.println("Temperature:");
        System.out.println(" 1. Hot");
        System.out.println(" 2. Iced");
        int choice = promptInt("Enter number", 1, 2);
        return choice == 1 ? Temperature.HOT : Temperature.ICED;
    }

    private int promptInt(String label, int min, int max) {
        while (true) {
            System.out.print(label + ": ");
            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                if (val >= min && val <= max) return val;
            } catch (NumberFormatException ignored) {}
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }
}