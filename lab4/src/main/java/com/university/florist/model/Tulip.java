package com.university.florist.model;

public class Tulip extends Flower {
    private final boolean isDoublePetaled;

    public Tulip(String name, double price, int freshnessLevel, double stemLength, boolean isDoublePetaled) {
        super(name, price, freshnessLevel, stemLength);
        this.isDoublePetaled = isDoublePetaled;
    }

    public boolean isDoublePetaled() {
        return isDoublePetaled;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [doublePetaled=%b]", isDoublePetaled);
    }
}
