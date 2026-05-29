package com.marginalia.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private final List<MenuItem> items;
    private final LocalDateTime timestamp;

    public Order() {
        this.items = new ArrayList<>();
        this.timestamp = LocalDateTime.now();
    }

    public void addItem(MenuItem item) {
        items.add(0, item);
    }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<MenuItem> getItems() {
        return Collections.unmodifiableList(items);   // *for read only
    }

    public double getTotal() {
        return items.stream()
                .mapToDouble(MenuItem::calculatePrice)
                .sum();
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
