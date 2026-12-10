package com.university.lab7.service;

import com.university.lab7.functional.PolygonContainmentChecker;
import com.university.lab7.model.Point;

import java.util.function.BiPredicate;

public class Task30PolygonService {

    private static final double EPSILON = 1e-9;

    public boolean checkWithCustomInterface(double[] vertices, Point point) {
        PolygonContainmentChecker checker = Task30PolygonService::containsPoint;
        return checker.isInside(vertices, point);
    }

    public boolean checkWithStandardInterface(double[] vertices, Point point) {
        BiPredicate<double[], Point> checker = Task30PolygonService::containsPoint;
        return checker.test(vertices, point);
    }

    public static boolean containsPoint(double[] vertices, Point point) {
        if (vertices == null || point == null) {
            throw new IllegalArgumentException("Vertices array and target point must not be null.");
        }
        if (vertices.length < 6 || vertices.length % 2 != 0) {
            throw new IllegalArgumentException("Polygon must contain an even number of coordinates (at least 6 for 3 vertices).");
        }

        int vertexCount = vertices.length / 2;
        double px = point.x();
        double py = point.y();
        boolean inside = false;

        for (int i = 0, j = vertexCount - 1; i < vertexCount; j = i++) {
            double xi = vertices[2 * i];
            double yi = vertices[2 * i + 1];
            double xj = vertices[2 * j];
            double yj = vertices[2 * j + 1];

            if (isPointOnSegment(px, py, xi, yi, xj, yj)) {
                return true;
            }

            boolean intersects = ((yi > py) != (yj > py))
                    && (px < (xj - xi) * (py - yi) / (yj - yi) + xi);
            if (intersects) {
                inside = (inside == false);
            }
        }

        return inside;
    }

    private static boolean isPointOnSegment(double px, double py, double x1, double y1, double x2, double y2) {
        double crossProduct = (py - y1) * (x2 - x1) - (px - x1) * (y2 - y1);
        if (Math.abs(crossProduct) > EPSILON) {
            return false;
        }
        double minX = Math.min(x1, x2) - EPSILON;
        double maxX = Math.max(x1, x2) + EPSILON;
        double minY = Math.min(y1, y2) - EPSILON;
        double maxY = Math.max(y1, y2) + EPSILON;
        return px >= minX && px <= maxX && py >= minY && py <= maxY;
    }
}
