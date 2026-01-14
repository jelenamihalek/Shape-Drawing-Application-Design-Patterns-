package geometry;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CircleTest {

    private Circle circle;
    private Point center;

    @BeforeEach
    void setUp() {
        center = new Point(10, 10);
        circle = new Circle(center, 5, false, Color.BLACK, Color.RED);
    }

    @Test
    void constructorShouldSetCenterAndRadius() {
        assertEquals(center, circle.getCenter());
        assertEquals(5, circle.getRadius());
    }

    @Test
    void areaShouldBeCorrect() {
        assertEquals(Math.PI * 25, circle.area());
    }

    @Test
    void circumferenceShouldBeCorrect() {
        assertEquals(2 * Math.PI * 5, circle.circumference());
    }

    @Test
    void containsShouldReturnTrueForPointInsideCircle() {
        assertTrue(circle.contains(12, 12));
    }

    @Test
    void containsShouldReturnFalseForPointOutsideCircle() {
        assertFalse(circle.contains(30, 30));
    }

    @Test
    void containsPointShouldReturnTrue() {
        Point p = new Point(11, 11);
        assertTrue(circle.contains(p));
    }

    @Test
    void equalsShouldReturnTrueForSameCenterAndRadius() {
        Circle same = new Circle(new Point(10, 10), 5);
        assertEquals(circle, same);
    }

    @Test
    void equalsShouldReturnFalseForDifferentRadius() {
        Circle different = new Circle(new Point(10, 10), 10);
        assertNotEquals(circle, different);
    }

    @Test
    void moveToShouldMoveCenter() {
        circle.moveTo(20, 30);

        assertEquals(20, circle.getCenter().getX());
        assertEquals(30, circle.getCenter().getY());
    }

    @Test
    void moveByShouldMoveCenterRelatively() {
        circle.moveBy(5, 5);

        assertEquals(15, circle.getCenter().getX());
        assertEquals(15, circle.getCenter().getY());
    }

    @Test
    void compareToShouldCompareByArea() {
        Circle smaller = new Circle(new Point(0, 0), 3);

        assertTrue(circle.compareTo(smaller) > 0);
        assertTrue(smaller.compareTo(circle) < 0);
        assertEquals(0, circle.compareTo(new Circle(new Point(10, 10), 5)));
    }

    @Test
    void setRadiusShouldThrowExceptionForNegativeValue() {
        Exception exception = assertThrows(Exception.class, () -> {
            circle.setRadius(-5);
        });

        assertEquals("Vrednost radiusa ne sme biti negativna", exception.getMessage());
    }

    @Test
    void cloneItShouldCreateEqualButDifferentObject() {
        Circle clone = (Circle) circle.cloneIt();

        assertEquals(circle, clone);
        assertNotSame(circle, clone);
        assertNotSame(circle.getCenter(), clone.getCenter());
    }
}
