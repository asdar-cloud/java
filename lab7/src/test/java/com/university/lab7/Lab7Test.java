package com.university.lab7;

import com.university.lab7.model.Point;
import com.university.lab7.service.Task15PointSortingService;
import com.university.lab7.service.Task1CurryingService;
import com.university.lab7.service.Task30PolygonService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class Lab7Test {

    @Test
    void testTask1CurryingBothWays() {
        Task1CurryingService service = new Task1CurryingService();

        assertEquals(15.0, service.customCurriedAdder().applyFirst(10.0).applySecond(5.0), 1e-9);
        assertEquals(15.0, service.standardCurriedAdder().apply(10.0).applyAsDouble(5.0), 1e-9);

        assertTrue(service.customCurriedRegexMatcher().applyFirst("\\d+").applySecond("12345"));
        assertTrue(service.standardCurriedRegexMatcher().apply("\\d+").test("12345"));
        assertFalse(service.standardCurriedRegexMatcher().apply("\\d+").test("12a45"));

        String[] expected = {"one", "two", "three"};
        assertArrayEquals(expected, service.customCurriedRegexSplitter().applyFirst(",").applySecond("one,two,three"));
        assertArrayEquals(expected, service.standardCurriedRegexSplitter().apply(",").apply("one,two,three"));
    }

    @Test
    void testTask15PointSortingBothWays() {
        Task15PointSortingService service = new Task15PointSortingService();

        List<Point> input = List.of(
                new Point(4, 3),
                new Point(1, 0),
                new Point(2, 2)
        );

        List<Point> customSorted = service.sortPointsWithCustomInterface(input);
        List<Point> standardSorted = service.sortPointsWithStandardInterface(input);

        assertEquals(customSorted, standardSorted);
        assertEquals("(1:0), (2:2), (4:3)", service.formatPoints(standardSorted));
    }

    @Test
    void testTask30PolygonContainmentBothWays() {
        Task30PolygonService service = new Task30PolygonService();

        double[] concavePolygon = {
                0, 0,
                6, 0,
                6, 6,
                3, 3,
                0, 6
        };

        Point inside = new Point(1.5, 2.0);
        Point outsideInConcavity = new Point(3.0, 5.0);
        Point farOutside = new Point(10.0, 10.0);
        Point onEdge = new Point(3.0, 0.0);

        assertTrue(service.checkWithCustomInterface(concavePolygon, inside));
        assertTrue(service.checkWithStandardInterface(concavePolygon, inside));

        assertFalse(service.checkWithCustomInterface(concavePolygon, outsideInConcavity));
        assertFalse(service.checkWithStandardInterface(concavePolygon, outsideInConcavity));

        assertFalse(service.checkWithCustomInterface(concavePolygon, farOutside));
        assertFalse(service.checkWithStandardInterface(concavePolygon, farOutside));

        assertTrue(service.checkWithCustomInterface(concavePolygon, onEdge));
        assertTrue(service.checkWithStandardInterface(concavePolygon, onEdge));

        assertThrows(IllegalArgumentException.class, () ->
                service.checkWithCustomInterface(new double[]{1, 2, 3}, inside));
    }
}
