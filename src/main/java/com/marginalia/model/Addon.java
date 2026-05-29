package com.marginalia.model;
import com.marginalia.model.enums.AddonType;
import com.marginalia.model.interfaces.Chargeable;

public class Addon implements Chargeable {

    private final String id;
    private final String name;
    private final AddonType type;
    private final double price;
    private boolean available;

    public Addon(String id, String name, AddonType type, double price, boolean available) {
        this.available = available;
        this.price = price;
        this.type = type;
        this.name = name;
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public AddonType getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public double calculatePrice() {
        return price;
    }

    @Override
    public String toString() {
        return price > 0
                ? String.format("%s (+$%.2f)", name, price) : name;
    }
}
