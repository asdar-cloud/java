package com.university.florist.model;

import java.util.Objects;

public abstract class Flower {
    private final String name;
    private final double price;
    private final int freshnessLevel;
    private final double stemLength;

    protected Flower(String name, double price, int freshnessLevel, double stemLength) {
        this.name = name;
        this.price = price;
        this.freshnessLevel = freshnessLevel;
        this.stemLength = stemLength;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getFreshnessLevel() {
        return freshnessLevel;
    }

    public double getStemLength() {
        return stemLength;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Flower flower = (Flower) o;
        return Double.compare(flower.price, price) == 0
                && freshnessLevel == flower.freshnessLevel
                && Double.compare(flower.stemLength, stemLength) == 0
                && Objects.equals(name, flower.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, freshnessLevel, stemLength);
    }

    @Override
    public String toString() {
        return String.format("%s '%s' (price=%.2f, freshness=%d/10, stem=%.1f cm)",
                getClass().getSimpleName(), name, price, freshnessLevel, stemLength);
    }
}
