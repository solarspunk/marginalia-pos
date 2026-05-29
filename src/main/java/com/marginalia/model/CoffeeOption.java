package com.marginalia.model;

import com.marginalia.model.enums.CoffeeType;
import com.marginalia.model.enums.Size;

public class CoffeeOption {

    private final CoffeeType type;
    private final String displayName;
    protected final double smallPrice;
    protected final double mediumPrice;
    protected final double largePrice;
    private boolean available;

    public CoffeeOption(CoffeeType type, String displayName,
                        double smallPrice, double mediumPrice, double largePrice,
                        boolean available) {
        this.type = type;
        this.displayName = displayName;
        this.smallPrice = smallPrice;
        this.mediumPrice = mediumPrice;
        this.largePrice = largePrice;
        this.available = available;
    }

    public double getPriceForSize(Size size) {
        return switch (size) {
            case SMALL  -> smallPrice;
            case MEDIUM -> mediumPrice;
            case LARGE  -> largePrice;
        };
    }

    public CoffeeType getType() { return type; }
    public String getDisplayName() { return displayName; }
    public boolean isAvailable() { return available; }

    @Override
    public String toString() {
        return String.format("%-22s $%.2f / $%.2f / $%.2f",
                displayName, smallPrice, mediumPrice, largePrice);
    }

    public boolean isOneSize() { return false; }
}