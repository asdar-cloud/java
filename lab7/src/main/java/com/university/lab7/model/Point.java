package com.university.lab7.model;

public record Point(double x, double y) {
    public double distanceSquaredFromOrigin() {
        return x * x + y * y;
    }

    public double distanceFromOrigin() {
        return Math.hypot(x, y);
    }

    @Override
    public String toString() {
        String xStr = (x % 1 == 0) ? String.valueOf((long) x) : String.valueOf(x);
        String yStr = (y % 1 == 0) ? String.valueOf((long) y) : String.valueOf(y);
        return "(" + xStr + ":" + yStr + ")";
    }
}
