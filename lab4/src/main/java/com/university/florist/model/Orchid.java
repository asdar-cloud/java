package com.university.florist.model;

public class Orchid extends Flower {
    private final int branchCount;

    public Orchid(String name, double price, int freshnessLevel, double stemLength, int branchCount) {
        super(name, price, freshnessLevel, stemLength);
        this.branchCount = branchCount;
    }

    public int getBranchCount() {
        return branchCount;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [branches=%d]", branchCount);
    }
}
