package com.university.florist.model;

import java.util.Objects;

public class Accessory {
    private final String title;
    private final double price;

    public Accessory(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Accessory accessory = (Accessory) o;
        return Double.compare(accessory.price, price) == 0 && Objects.equals(title, accessory.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, price);
    }

    @Override
    public String toString() {
        return String.format("Accessory '%s' (price=%.2f)", title, price);
    }
}
