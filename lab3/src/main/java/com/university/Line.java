package com.university;

import java.util.Objects;
import java.util.Optional;

public class Line {
    private final Fraction a;
    private final Fraction b;
    private final Fraction c;

    public Line(Fraction a, Fraction b, Fraction c) {
        if (a.isZero() && b.isZero()) {
            throw new IllegalArgumentException("Coefficients A and B cannot both be zero.");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public Fraction getA() {
        return a;
    }

    public Fraction getB() {
        return b;
    }

    public Fraction getC() {
        return c;
    }

    public Optional<Point> getXAxisIntersection() {
        if (a.isZero()) {
            return Optional.empty();
        }
        Fraction x = c.negate().divide(a);
        return Optional.of(new Point(x, Fraction.ZERO));
    }

    public Optional<Point> getYAxisIntersection() {
        if (b.isZero()) {
            return Optional.empty();
        }
        Fraction y = c.negate().divide(b);
        return Optional.of(new Point(Fraction.ZERO, y));
    }

    public boolean isParallelTo(Line other) {
        Fraction det = this.a.multiply(other.b).subtract(other.a.multiply(this.b));
        return det.isZero();
    }

    public boolean isCoincidentWith(Line other) {
        if (isParallelTo(other) == false) {
            return false;
        }
        Fraction detAC = this.a.multiply(other.c).subtract(other.a.multiply(this.c));
        Fraction detBC = this.b.multiply(other.c).subtract(other.b.multiply(this.c));
        return detAC.isZero() && detBC.isZero();
    }

    public Optional<Point> intersect(Line other) {
        Fraction det = this.a.multiply(other.b).subtract(other.a.multiply(this.b));
        if (det.isZero()) {
            return Optional.empty();
        }
        Fraction detX = this.b.multiply(other.c).subtract(other.b.multiply(this.c));
        Fraction detY = other.a.multiply(this.c).subtract(this.a.multiply(other.c));

        return Optional.of(new Point(detX.divide(det), detY.divide(det)));
    }

    public Fraction getNormalizedSlopeKey() {
        if (b.isZero()) {
            return null;
        }
        return a.divide(b);
    }

    @Override
    public String toString() {
        return String.format("(%s)x + (%s)y + (%s) = 0", a, b, c);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Line line = (Line) o;
        return Objects.equals(a, line.a) && Objects.equals(b, line.b) && Objects.equals(c, line.c);
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b, c);
    }
}