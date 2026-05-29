package com.marginalia.model;
import com.marginalia.model.interfaces.Chargeable;

public abstract class MenuItem implements Chargeable {

    protected final String id;
    protected final String name;
    protected boolean available;
    protected boolean seasonal;

    public MenuItem(String id, String name, boolean available, boolean seasonal)
    {
        this.id = id;
        this.name = name;
        this.available = available;
        this.seasonal = seasonal;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public boolean isAvailable() { return available; }
    public boolean isSeasonal() { return seasonal; }

    public void setAvailable(boolean available) { this.available = available; }
    public void setSeasonal(boolean seasonal) { this.seasonal  = seasonal; }

    @Override
    public abstract double calculatePrice();

    @Override
    public abstract String toString();
}