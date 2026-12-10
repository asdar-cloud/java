package com.university.lab7.service;

import com.university.lab7.functional.PointDistanceComparator;
import com.university.lab7.model.Point;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Task15PointSortingService {

    public List<Point> sortPointsWithCustomInterface(List<Point> points) {
        PointDistanceComparator customComparator = (p1, p2) ->
                Double.compare(p1.distanceSquaredFromOrigin(), p2.distanceSquaredFromOrigin());

        List<Point> sorted = new ArrayList<>(points);
        sorted.sort(customComparator::compareByOriginDistance);
        return sorted;
    }

    public List<Point> sortPointsWithStandardInterface(List<Point> points) {
        Comparator<Point> standardComparator =
                Comparator.comparingDouble(Point::distanceSquaredFromOrigin);

        return points.stream()
                .sorted(standardComparator)
                .collect(Collectors.toList());
    }

    public String formatPoints(List<Point> points) {
        return points.stream()
                .map(Point::toString)
                .collect(Collectors.joining(", "));
    }
}
