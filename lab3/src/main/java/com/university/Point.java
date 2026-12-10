package com.university;

public record Point(Fraction x, Fraction y) {
    @Override
    public String toString() {
        return String.format("(%s; %s)", x, y);
    }
}