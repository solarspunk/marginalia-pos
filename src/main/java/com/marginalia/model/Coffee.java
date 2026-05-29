package com.marginalia.model;
import com.marginalia.model.enums.Size;
import com.marginalia.model.enums.Temperature;
import com.marginalia.model.interfaces.Customizable;
import java.util.ArrayList;
import java.util.List;

public class Coffee extends MenuItem implements Customizable {

    private static final double DECAF_SURCHARGE = 0.50;

    private final CoffeeOption coffeeOption;
    private final Size size;
    private final Temperature temperature;
    private final boolean caffeinated;
    private final List<Addon> addons;

    public Coffee(CoffeeOption coffeeOption, Size size, Temperature temperature, boolean caffeinated) {
        super(
            coffeeOption.getType().name().toLowerCase(),
            coffeeOption.getDisplayName(),
            true,
            false
        );
        this.coffeeOption = coffeeOption;
        this.size = size;
        this.temperature = temperature;
        this.caffeinated = caffeinated;
        this.addons = new ArrayList<>();
    }

    @Override
    public void addAddon(Addon addon) { addons.add(addon); }

    @Override
    public void removeAddon(Addon addon) { addons.remove(addon); }

    @Override
    public List<Addon> getAddons() {return new ArrayList<>(addons); }

    @Override
    public double calculatePrice() {
        double price = coffeeOption.getPriceForSize(size);
        if (!caffeinated) price += DECAF_SURCHARGE;
        for (Addon a : addons) price += a.calculatePrice();
        return price;
    }

    public CoffeeOption getCoffeeOption() { return coffeeOption; }
    public Size getSize() { return size; }
    public Temperature getTemperature() { return temperature; }
    public boolean isCaffeinated() { return caffeinated; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s %s (%s)%s",
                size, coffeeOption.getDisplayName(),
                temperature,
                caffeinated ? "" : " [Decaf]"));

        if (!addons.isEmpty()) {
            sb.append("\n    Add-ons:");
            for (Addon a : addons) {
                sb.append("\n      - ").append(a);
            }
        }
        sb.append(String.format("%n    Subtotal: $%.2f", calculatePrice()));
        return sb.toString();
    }
}