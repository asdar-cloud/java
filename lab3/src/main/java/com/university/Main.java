// Определить класс Прямая на плоскости (в пространстве), 
// параметры которой задаются с помощью Рациональной Дроби. 
// Определить точки пересечения прямой с осями координат.
// Определить координаты пересечения двух прямых.
// Создать массив/список/множество объектов и определить группы параллельных прямых

package com.university;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        List<Line> lines = List.of(
            new Line(new Fraction(1, 2), new Fraction(-1), new Fraction(3)),
            new Line(new Fraction(2, 4), new Fraction(-1), new Fraction(-5)),
            new Line(new Fraction(3), new Fraction(2), new Fraction(-6)),
            new Line(new Fraction(6), new Fraction(4), new Fraction(1)),
            new Line(new Fraction(1), new Fraction(0), new Fraction(-4)),
            new Line(new Fraction(2), new Fraction(0), new Fraction(7))
        );

        System.out.printf("=== Axis Intersections ===%n");
        for (Line line : lines) {
            Optional<Point> xInt = line.getXAxisIntersection();
            Optional<Point> yInt = line.getYAxisIntersection();
            System.out.printf("Line: %-30s | OX: %-12s | OY: %-12s%n",
                line,
                xInt.map(Point::toString).orElse("none"),
                yInt.map(Point::toString).orElse("none")
            );
        }

        System.out.printf("%n=== Intersection of Line 0 and Line 2 ===%n");
        Line l1 = lines.get(0);
        Line l2 = lines.get(2);
        l1.intersect(l2).ifPresentOrElse(
            p -> System.out.printf("%s and %s intersect at %s%n", l1, l2, p),
            () -> System.out.printf("%s and %s are parallel or coincident%n", l1, l2)
        );

        System.out.printf("%n=== Groups of Parallel Lines ===%n");
        Map<Optional<Fraction>, List<Line>> parallelGroups = groupParallelLines(lines);
        int groupNumber = 1;
        for (Map.Entry<Optional<Fraction>, List<Line>> entry : parallelGroups.entrySet()) {
            String slopeDesc = entry.getKey()
                .map(k -> "A/B = " + k)
                .orElse("Vertical (B = 0)");
            System.out.printf("Group %d (%s):%n", groupNumber++, slopeDesc);
            for (Line line : entry.getValue()) {
                System.out.printf("  - %s%n", line);
            }
        }
    }

    public static Map<Optional<Fraction>, List<Line>> groupParallelLines(List<Line> lines) {
        Map<Optional<Fraction>, List<Line>> groups = new HashMap<>();
        for (Line line : lines) {
            Optional<Fraction> key = Optional.ofNullable(line.getNormalizedSlopeKey());
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(line);
        }
        return groups;
    }
}