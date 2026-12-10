package com.university.lab7.functional;

import com.university.lab7.model.Point;

@FunctionalInterface
public interface PointDistanceComparator {
    int compareByOriginDistance(Point p1, Point p2);
}
