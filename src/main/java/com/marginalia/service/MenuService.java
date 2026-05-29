package com.marginalia.service;
import com.marginalia.model.Addon;
import com.marginalia.model.CoffeeOption;
import com.marginalia.model.OneSizeCoffee;
import com.marginalia.model.Pastry;
import com.marginalia.model.enums.AddonType;
import com.marginalia.model.enums.CoffeeType;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class MenuService {

    private static final String BASE_PATH = "/data/menus/base-menu.csv";
    private static final String SEASONAL_PATH = "/data/menus/seasonal-menu.csv";

    public List<CoffeeOption> getAvailableCoffeeOptions() {
        return loadAllCoffeeOptions().stream()
                .filter(CoffeeOption::isAvailable)
                .toList();
    }

    public List<Addon> getAvailableRegularAddons() {
        return loadAllAddons().stream()
                .filter(a -> a.isAvailable() && a.getType() == AddonType.REGULAR)
                .toList();
    }

    public List<Addon> getAvailablePremiumAddons() {
        return loadAllAddons().stream()
                .filter(a -> a.isAvailable() && a.getType() == AddonType.PREMIUM)
                .toList();
    }

    public List<Pastry> getAvailablePastries() {
        return loadAllPastries().stream()
                .filter(Pastry::isAvailable)
                .toList();
    }

    public List<String> getAvailableTeaFlavors() {
        return loadTeaFlavors();
    }

    public Pastry getPastryOfTheDay() {
        List<Pastry> seasonal = parsePastries(SEASONAL_PATH).stream()
                .filter(Pastry::isAvailable)
                .toList();
        if (!seasonal.isEmpty()) return seasonal.get(0);

        List<Pastry> base = parsePastries(BASE_PATH).stream()
                .filter(Pastry::isAvailable)
                .toList();
        if (!base.isEmpty()) return base.get(0);
        return null;
    }

    public List<CoffeeOption> loadAllCoffeeOptions() {
        List<CoffeeOption> list = new ArrayList<>(parseCoffeeOptions(BASE_PATH));
        list.addAll(parseOneSizeCoffeeOptions(BASE_PATH));
        list.addAll(parseOneSizeCoffeeOptions(SEASONAL_PATH));
        list.addAll(parseCoffeeOptions(SEASONAL_PATH));
        return list;
    }

    public List<Addon> loadAllAddons() {
        List<Addon> list = new ArrayList<>(parseAddons(BASE_PATH));
        list.addAll(parseAddons(SEASONAL_PATH));
        return list;
    }

    public List<Pastry> loadAllPastries() {
        List<Pastry> list = new ArrayList<>(parsePastries(BASE_PATH));
        list.addAll(parsePastries(SEASONAL_PATH));
        return list;
    }

    public List<String> loadTeaFlavors() {
        List<String> list = new ArrayList<>(parseTeaFlavors(BASE_PATH));
        list.addAll(parseTeaFlavors(SEASONAL_PATH));
        return list;
    }

    private List<CoffeeOption> parseCoffeeOptions(String path) {
        List<CoffeeOption> options = new ArrayList<>();
        for (String[] row : readRows(path, "COFFEE")) {
            try {
                com.marginalia.model.enums.CoffeeType type = com.marginalia.model.enums.CoffeeType.valueOf(row[1].trim().toUpperCase());
                String name = row[2].trim();
                double small = Double.parseDouble(row[3].trim());
                double medium = Double.parseDouble(row[4].trim());
                double large = Double.parseDouble(row[5].trim());
                boolean avail = Boolean.parseBoolean(row[7].trim());
                options.add(new CoffeeOption(type, name, small, medium, large, avail));
            } catch (Exception e) {
            }
        }
        return options;
    }

    private List<Addon> parseAddons(String path) {
        List<Addon> addons = new ArrayList<>();
        for (String[] row : readRows(path, "ADDON")) {
            try {
                String id = row[1].trim();
                String name = row[2].trim();
                double price = Double.parseDouble(row[3].trim());
                AddonType type = AddonType.valueOf(row[6].trim().toUpperCase());
                boolean avail = Boolean.parseBoolean(row[7].trim());
                addons.add(new Addon(id, name, type, price, avail));
            } catch (Exception e) {
                System.out.println("Skipping bad ADDON row: " + String.join(",", row));
            }
        }
        return addons;
    }

    private List<Pastry> parsePastries(String path) {
        List<Pastry> pastries = new ArrayList<>();
        boolean seasonal = path.contains("seasonal");
        for (String[] row : readRows(path, "PASTRY")) {
            try {
                String id = row[1].trim();
                String name = row[2].trim();
                double price = Double.parseDouble(row[3].trim());
                boolean avail = Boolean.parseBoolean(row[7].trim());
                pastries.add(new Pastry(id, name, price, seasonal));
            } catch (Exception e) {
                System.out.println("Skipping bad PASTRY row: " + String.join(",", row));
            }
        }
        return pastries;
    }

    private List<String> parseTeaFlavors(String path) {
        List<String> flavors = new ArrayList<>();
        for (String[] row : readRows(path, "TEA")) {
            try {
                flavors.add(row[2].trim());
            } catch (Exception e) {
                System.out.println("Skipping bad TEA row: " + String.join(",", row));
            }
        }
        return flavors;
    }

    private List<String[]> readRows(String path, String rowType) {
        List<String[]> rows = new ArrayList<>();
        try {
            InputStream is = getClass().getResourceAsStream(path);
            if (is == null) {
                System.out.println("File not found: " + path);
                return rows;
            }
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String line;
            boolean header = true;
            while ((line = reader.readLine()) != null) {
                if (header) { header = false; continue; }
                if (line.isBlank()) continue;
                String[] parts = line.split(",", -1);
                if (parts[0].trim().equalsIgnoreCase(rowType)) {
                    rows.add(parts);
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading " + path + ": " + e.getMessage());
        }
        return rows;
    }

    private List<CoffeeOption> parseOneSizeCoffeeOptions(String path) {
        List<CoffeeOption> options = new ArrayList<>();
        for (String[] row : readRows(path, "COFFEE_ONE_SIZE")) {
            try {
                CoffeeType type = CoffeeType.valueOf(row[1].trim().toUpperCase());
                String name = row[2].trim();
                double price = Double.parseDouble(row[3].trim());
                boolean avail = Boolean.parseBoolean(row[7].trim());
                options.add(new OneSizeCoffee(type, name, price, avail));
            } catch (Exception e) {
            }
        }
        return options;
    }
}