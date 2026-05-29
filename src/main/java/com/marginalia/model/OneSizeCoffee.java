package com.marginalia.model;
import com.marginalia.model.enums.CoffeeType;
import com.marginalia.model.enums.Size;

public class OneSizeCoffee extends CoffeeOption {
//all espresso drinks and cortado/romano
    public OneSizeCoffee(CoffeeType type, String displayName, double smallPrice, boolean available) {
        super(type, displayName, smallPrice, smallPrice, smallPrice, available);
    }

    @Override
    public boolean isOneSize() {
        return true;
    }

    @Override
    public String toString() {
        return String.format("%-22s $%.2f", getDisplayName(), getPriceForSize(Size.SMALL));
    }
}
