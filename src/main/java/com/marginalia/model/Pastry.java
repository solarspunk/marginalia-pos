package com.marginalia.model;

public class Pastry extends MenuItem {

    private final double basePrice;
    private boolean warmed;

    public Pastry(String id, String name, double basePrice, boolean seasonal) {
        super(id, name, true, seasonal);
        this.basePrice = basePrice;
        this.warmed = false;
    }

    public boolean isWarmed() { return warmed; }
    public void    setWarmed(boolean w) { this.warmed = w; }

    @Override
    public double calculatePrice() {
        return basePrice;
    }

    @Override
    public String toString() {
        return String.format("%s%s  —  $%.2f",
                name,
                warmed ? " [Warmed]" : "",
                calculatePrice());
    }
}