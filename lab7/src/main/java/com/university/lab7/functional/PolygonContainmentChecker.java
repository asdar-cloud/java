package com.university.lab7.functional;

import com.university.lab7.model.Point;

@FunctionalInterface
public interface PolygonContainmentChecker {
    boolean isInside(double[] polygonVertices, Point targetPoint);
}
