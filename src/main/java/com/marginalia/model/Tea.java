package com.marginalia.model;

import com.marginalia.model.enums.TeaType;

public class Tea extends MenuItem {

    private static final double CUP_PRICE = 3.50;
    private static final double MUG_PRICE = 4.50;
    private static final double TEAPOT_PRICE = 7.00;

    private final TeaType teaType;
    private final String  flavor;

    public Tea(TeaType teaType, String flavor) {
        super(flavor.toLowerCase().replace(" ", "_"), flavor, true, false);
        this.teaType = teaType;
        this.flavor = flavor;
    }

    public TeaType getTeaType() { return teaType; }
    public String  getFlavor()  { return flavor; }

    @Override
    public double calculatePrice() {
        return switch (teaType) {
            case CUP -> CUP_PRICE;
            case MUG -> MUG_PRICE;
            case TEAPOT -> TEAPOT_PRICE;
        };
    }

    @Override
    public String toString() {
        return String.format("%s (%s, %doz%s)  —  $%.2f",
                flavor,
                teaType,
                teaType.getOunces(),
                teaType.isRefillable() ? ", refillable" : "",
                calculatePrice());
    }
}