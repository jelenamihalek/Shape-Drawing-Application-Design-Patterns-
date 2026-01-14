package geometry;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RectangleTest {

    private Rectangle rectangle;
    private Point upperLeft;

    @BeforeEach
    void setUp() {
        upperLeft = new Point(10, 10);
        rectangle = new Rectangle(upperLeft, 20, 10, false, Color.BLACK, Color.RED);
    }

    @Test
    void constructorShouldSetUpperLeftPointWidthAndHeight() {
        assertEquals(upperLeft, rectangle.getUpperLeftPoint());
        assertEquals(20, rectangle.getWidth());
        assertEquals(10, rectangle.getHeight());
    }

    @Test
    void areaShouldBeCorrect() {
        assertEquals(200, rectangle.area());
    }

    @Test
    void containsShouldReturnTrueForPointInsideRectangle() {
        assertTrue(rectangle.contains(15, 15));
    }

    @Test
    void containsShouldReturnFalseForPointOutsideRectangle() {
        assertFalse(rectangle.contains(50, 50));
    }

    @Test
    void containsPointShouldReturnTrue() {
        Point p = new Point(12, 12);
        assertTrue(rectangle.contains(p));
    }

    @Test
    void containsPointShouldReturnFalse() {
        Point p = new Point(5, 5);
        assertFalse(rectangle.contains(p));
    }

    @Test
    void equalsShouldReturnTrueForSameRectangle() {
        Rectangle same = new Rectangle(new Point(10, 10), 20, 10);
        assertEquals(rectangle, same);
    }

    @Test
    void equalsShouldReturnFalseForDifferentWidth() {
        Rectangle different = new Rectangle(new Point(10, 10), 30, 10);
        assertNotEquals(rectangle, different);
    }

    @Test
    void moveByShouldMoveUpperLeftPointRelatively() {
        rectangle.moveBy(5, 5);

        assertEquals(15, rectangle.getUpperLeftPoint().getX());
        assertEquals(15, rectangle.getUpperLeftPoint().getY());
    }

    @Test
    void compareToShouldCompareByArea() {
        Rectangle smaller = new Rectangle(new Point(0, 0), 5, 5); // area = 25

        assertTrue(rectangle.compareTo(smaller) > 0);
        assertTrue(smaller.compareTo(rectangle) < 0);
        assertEquals(0, rectangle.compareTo(new Rectangle(new Point(10, 10), 20, 10)));
    }

    @Test
    void cloneItShouldCreateEqualButDifferentObject() {
        Rectangle clone = (Rectangle) rectangle.cloneIt();

        assertEquals(rectangle, clone);
        assertNotSame(rectangle, clone);
        assertNotSame(rectangle.getUpperLeftPoint(), clone.getUpperLeftPoint());
    }
}
