// Решить поставленную задачу двумя способами:
// При помощи функционального интерфейса, написанного вами.
// При помощи уже существующего в java функционального интерфейса.
// 1. С помощью каррирования реализовать функцию сложения двух чисел, функцию проверки строки на регулярное выражение, 
// функцию разбиения строки по регулярному выражению.

// 15. Создать N пар значений x, y, которые представляют координаты точки на плоскости. 
// Выстроить все точки по увеличению их удаленности от начала координат, и вывести отсортированный список точек на экран в формате: (X:Y).

// 30. Последовательность координат вершин многоугольника задана массивом чисел. Определить, лежит ли точка внутри многоугольника.

package com.university.lab7;

import com.university.lab7.model.Point;
import com.university.lab7.service.Task15PointSortingService;
import com.university.lab7.service.Task1CurryingService;
import com.university.lab7.service.Task30PolygonService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.List;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("=== Lab 7 Started ===");

        runTask1();
        runTask15();
        runTask30();

        logger.info("=== Lab 7 Finished ===");
    }

    private static void runTask1() {
        logger.info("--- Task 1: Currying (Custom vs Standard Functional Interfaces) ---");
        Task1CurryingService task1 = new Task1CurryingService();

        double sumCustom = task1.customCurriedAdder().applyFirst(12.5).applySecond(7.5);
        double sumStandard = task1.standardCurriedAdder().apply(12.5).applyAsDouble(7.5);
        logger.info("Addition (12.5 + 7.5): custom={}, standard={}", sumCustom, sumStandard);

        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        String sampleEmail = "student@bsu.by";
        boolean matchCustom = task1.customCurriedRegexMatcher().applyFirst(emailRegex).applySecond(sampleEmail);
        boolean matchStandard = task1.standardCurriedRegexMatcher().apply(emailRegex).test(sampleEmail);
        logger.info("Regex match ('{}' against '{}'): custom={}, standard={}", sampleEmail, emailRegex, matchCustom, matchStandard);

        String splitRegex = "[,;\s]+";
        String rawItems = "Java, C++; Go   Bash";
        String[] splitCustom = task1.customCurriedRegexSplitter().applyFirst(splitRegex).applySecond(rawItems);
        String[] splitStandard = task1.standardCurriedRegexSplitter().apply(splitRegex).apply(rawItems);
        logger.info("Regex split ('{}'): custom={}, standard={}",
                rawItems, Arrays.toString(splitCustom), Arrays.toString(splitStandard));
    }

    private static void runTask15() {
        logger.info("--- Task 15: Sorting Points by Distance from Origin ---");
        Task15PointSortingService task15 = new Task15PointSortingService();

        List<Point> points = List.of(
                new Point(5, 5),
                new Point(1, 1),
                new Point(0, 4),
                new Point(-3, 4),
                new Point(2, -1)
        );

        List<Point> sortedCustom = task15.sortPointsWithCustomInterface(points);
        List<Point> sortedStandard = task15.sortPointsWithStandardInterface(points);

        logger.info("Original points: {}", task15.formatPoints(points));
        logger.info("Sorted (Custom interface):   {}", task15.formatPoints(sortedCustom));
        logger.info("Sorted (Standard interface): {}", task15.formatPoints(sortedStandard));
    }

    private static void runTask30() {
        logger.info("--- Task 30: Point Inside Polygon ---");
        Task30PolygonService task30 = new Task30PolygonService();

        double[] polygon = {
                0.0, 0.0,
                6.0, 0.0,
                6.0, 6.0,
                3.0, 3.0,
                0.0, 6.0
        };

        Point insidePoint = new Point(1.0, 2.0);
        Point outsidePoint = new Point(3.0, 5.0);
        Point edgePoint = new Point(3.0, 0.0);

        logger.info("Point {} inside polygon: custom={}, standard={}",
                insidePoint,
                task30.checkWithCustomInterface(polygon, insidePoint),
                task30.checkWithStandardInterface(polygon, insidePoint));

        logger.info("Point {} inside polygon: custom={}, standard={}",
                outsidePoint,
                task30.checkWithCustomInterface(polygon, outsidePoint),
                task30.checkWithStandardInterface(polygon, outsidePoint));

        logger.info("Point {} (on boundary) inside polygon: custom={}, standard={}",
                edgePoint,
                task30.checkWithCustomInterface(polygon, edgePoint),
                task30.checkWithStandardInterface(polygon, edgePoint));
    }
}
