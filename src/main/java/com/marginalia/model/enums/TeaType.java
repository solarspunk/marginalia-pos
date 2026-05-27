package com.marginalia.model.enums;

public enum TeaType {
    CUP(8, false, false),
    MUG(16, false, false),
    TEAPOT(32, true, true);

    private final int ounces;
    private final boolean refillable;
    private final boolean withTeaLeaves;

    TeaType(int ounces, boolean refillable, boolean hasTeaLeaves) {
        this.ounces = ounces;
        this.refillable = refillable;
        this.withTeaLeaves = hasTeaLeaves;
    }

    public int getOunces() {
        return ounces;
    }

    public boolean isRefillable() {
        return refillable;
    }

    public boolean comesWithTeaLeaves() {
        return withTeaLeaves;
    }
}
