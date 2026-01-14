package geometry;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class LineTest {

    private Line line;
    private Point start;
    private Point end;

    @BeforeEach
    void setUp() {
        start = new Point(0, 0);
        end = new Point(3, 4); // dužina = 5
        line = new Line(start, end, false, Color.BLACK);
    }

    @Test
    void constructorShouldSetPoints() {
        assertEquals(start, line.getStartPoint());
        assertEquals(end, line.getEndPoint());
    }

    @Test
    void lengthShouldBeCorrect() {
        assertEquals(5.0, line.length());
    }

    @Test
    void equalsShouldReturnTrueForSamePoints() {
        Line same = new Line(new Point(0, 0), new Point(3, 4));
        assertEquals(line, same);
    }

    @Test
    void equalsShouldReturnFalseForDifferentLines() {
        Line different = new Line(new Point(1, 1), new Point(3, 4));
        assertNotEquals(line, different);
    }

    @Test
    void containsShouldReturnTrueForPointOnLine() {
        assertTrue(line.contains(1, 1));
    }

    @Test
    void containsShouldReturnFalseForPointFarFromLine() {
        assertFalse(line.contains(10, 10));
    }

    @Test
    void middleOfLineShouldReturnCorrectPoint() {
        Point middle = line.middleOfLine();

        assertEquals(1, middle.getX());
        assertEquals(2, middle.getY());
    }

    @Test
    void moveByShouldMoveBothPoints() {
        line.moveBy(2, 3);

        assertEquals(2, line.getStartPoint().getX());
        assertEquals(3, line.getStartPoint().getY());
        assertEquals(5, line.getEndPoint().getX());
        assertEquals(7, line.getEndPoint().getY());
    }

    @Test
    void compareToShouldCompareByLength() {
        Line shorter = new Line(new Point(0, 0), new Point(1, 1)); // ~1.41

        assertTrue(line.compareTo(shorter) > 0);
        assertTrue(shorter.compareTo(line) < 0);
        assertEquals(0, line.compareTo(new Line(new Point(0, 0), new Point(3, 4))));
    }

    @Test
    void cloneItShouldCreateEqualButDifferentObject() {
        Line clone = (Line) line.cloneIt();

        assertEquals(line, clone);
        assertNotSame(line, clone);
        assertNotSame(line.getStartPoint(), clone.getStartPoint());
        assertNotSame(line.getEndPoint(), clone.getEndPoint());
    }
}
