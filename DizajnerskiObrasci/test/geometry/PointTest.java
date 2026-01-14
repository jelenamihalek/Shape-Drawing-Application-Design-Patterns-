package geometry;


import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class PointTest {

    private Point point;

    @BeforeEach
    void setUp() {
        point = new Point(10, 20, false, Color.BLACK);
    }

    @Test
    void constructorShouldSetCoordinates() {
        assertEquals(10, point.getX());
        assertEquals(20, point.getY());
    }

    @Test
    void distanceShouldBeCorrect() {
        double distance = point.distance(13, 24);
        assertEquals(5.0, distance);
    }

    @Test
    void containsShouldReturnTrueForClosePoint() {
        assertTrue(point.contains(11, 21));
    }

    @Test
    void containsShouldReturnFalseForFarPoint() {
        assertFalse(point.contains(20, 30));
    }

    @Test
    void equalsShouldReturnTrueForSameCoordinates() {
        Point same = new Point(10, 20);
        assertEquals(point, same);
    }

    @Test
    void equalsShouldReturnFalseForDifferentCoordinates() {
        Point different = new Point(5, 5);
        assertNotEquals(point, different);
    }

    @Test
    void equalsShouldReturnFalseForNonPointObject() {
        assertNotEquals(point, "not a point");
    }

    @Test
    void moveToShouldChangeCoordinates() {
        point.moveTo(50, 60);
        assertEquals(50, point.getX());
        assertEquals(60, point.getY());
    }

    @Test
    void moveByShouldMoveRelatively() {
        point.moveBy(5, 5);
        assertEquals(15, point.getX());
        assertEquals(25, point.getY());
    }

    @Test
    void compareToShouldCompareByDistanceFromOrigin() {
        Point p1 = new Point(3, 4);   // distance = 5
        Point p2 = new Point(6, 8);   // distance = 10

        assertTrue(p1.compareTo(p2) < 0);
        assertTrue(p2.compareTo(p1) > 0);
        assertEquals(0, p1.compareTo(new Point(3, 4)));
    }

    @Test
    void cloneItShouldCreateEqualButDifferentObject() {
        Point clone = (Point) point.cloneIt();

        assertEquals(point, clone);
        assertNotSame(point, clone);
    }
}

