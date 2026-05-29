package com.marginalia.service;
import com.marginalia.model.Order;

public class PricingService {

    private static final double TAX_RATE = 0.0975;

    public double getSubtotal(Order order) {
        return order.getTotal();
    }

    public double getTax(Order order) {
        return Math.round(getSubtotal(order) * TAX_RATE * 100.0) / 100.0;
    }

    public double getTotal(Order order) {
        return Math.round((getSubtotal(order) + getTax(order)) * 100.0) / 100.0;
    }

    public double calculateTipAmount(Order order, double tipPercent) {
        return Math.round(getSubtotal(order) * tipPercent * 100.0) / 100.0;
    }
}