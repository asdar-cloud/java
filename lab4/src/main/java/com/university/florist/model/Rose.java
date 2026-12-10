package com.university.florist.model;

public class Rose extends Flower {
    private final boolean hasThorns;

    public Rose(String name, double price, int freshnessLevel, double stemLength, boolean hasThorns) {
        super(name, price, freshnessLevel, stemLength);
        this.hasThorns = hasThorns;
    }

    public boolean hasThorns() {
        return hasThorns;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [thorns=%b]", hasThorns);
    }
}
