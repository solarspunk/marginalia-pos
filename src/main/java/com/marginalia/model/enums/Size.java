package com.marginalia.model.enums;

public enum Size {
    SMALL(12),
    MEDIUM(16),
    LARGE(20);

    private final int ounces;

    Size(int ounces) {
        this.ounces=ounces;
    }

    public int getOunces() {
        return ounces;
    }
}
