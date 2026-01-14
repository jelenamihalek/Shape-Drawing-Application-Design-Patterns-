package geometry;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DonutTest {

    private Donut donut;
    private Point center;

    @BeforeEach
    void setUp() {
        center = new Point(10, 10);
        donut = new Donut(center, 10, 5, false, Color.BLACK, Color.RED);
    }

    @Test
    void constructorShouldSetCenterAndRadii() {
        assertEquals(center, donut.getCenter());
        assertEquals(10, donut.getRadius());
        assertEquals(5, donut.getInnerRadius());
    }

    @Test
    void areaShouldBeCorrect() {
        double expectedArea = Math.PI * (10 * 10 - 5 * 5);
        assertEquals(expectedArea, donut.area());
    }

    @Test
    void equalsShouldReturnTrueForSameDonut() {
        Donut same = new Donut(new Point(10, 10), 10, 5);
        assertEquals(donut, same);
    }

    @Test
    void equalsShouldReturnFalseForDifferentInnerRadius() {
        Donut different = new Donut(new Point(10, 10), 10, 3);
        assertNotEquals(donut, different);
    }

    @Test
    void containsShouldReturnTrueForPointInRing() {
        // tačka između inner i outer radius
        assertTrue(donut.contains(18, 10));
    }

    @Test
    void containsShouldReturnFalseForPointInInnerHole() {
        assertFalse(donut.contains(12, 10));
    }

    @Test
    void containsShouldReturnFalseForPointOutsideDonut() {
        assertFalse(donut.contains(30, 30));
    }

    @Test
    void containsPointShouldReturnTrue() {
        Point p = new Point(18, 10);
        assertTrue(donut.contains(p));
    }

    @Test
    void moveToShouldMoveCenter() {
        donut.moveTo(20, 30);

        assertEquals(20, donut.getCenter().getX());
        assertEquals(30, donut.getCenter().getY());
    }

    @Test
    void moveByShouldMoveCenterRelatively() {
        donut.moveBy(5, 5);

        assertEquals(15, donut.getCenter().getX());
        assertEquals(15, donut.getCenter().getY());
    }

    @Test
    void compareToShouldCompareByArea() {
        Donut smaller = new Donut(new Point(0, 0), 8, 4);

        assertTrue(donut.compareTo(smaller) > 0);
        assertTrue(smaller.compareTo(donut) < 0);
        assertEquals(0, donut.compareTo(new Donut(new Point(10, 10), 10, 5)));
    }

    @Test
    void cloneItShouldCreateEqualButDifferentObject() {
        Donut clone = (Donut) donut.cloneIt();

        assertEquals(donut, clone);
        assertNotSame(donut, clone);
        assertNotSame(donut.getCenter(), clone.getCenter());
    }
}
