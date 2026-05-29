package com.marginalia.service;
import com.marginalia.model.MenuItem;
import com.marginalia.model.Order;

public class OrderService {

    private Order currentOrder;

    public Order startNewOrder() {
        currentOrder = new Order();
        return currentOrder;
    }

    public void addItem(MenuItem item) {
        currentOrder.addItem(item);
    }

    public void cancelOrder() {
        currentOrder = null;
    }

    public Order getCurrentOrder() {
        return currentOrder;
    }

    public boolean hasActiveOrder() {
        return currentOrder != null;
    }
}