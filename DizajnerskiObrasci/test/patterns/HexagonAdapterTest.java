package patterns;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import geometry.Point;
import patterns.adapter.HexagonAdapter;

class HexagonAdapterTest {

    private HexagonAdapter hexagon;

    @BeforeEach
    void setUp() {
        hexagon = new HexagonAdapter();
        hexagon.setX(10);
        hexagon.setY(10);
        hexagon.setR(5);
        hexagon.setColor(Color.BLACK);
        hexagon.setInnerColor(Color.RED);
    }

    @Test
    void moveToShouldSetExactCoordinates() {
        hexagon.moveTo(20, 30);

        assertEquals(20, hexagon.getX());
        assertEquals(30, hexagon.getY());
    }

    @Test
    void moveByShouldMoveRelatively() {
        hexagon.moveBy(5, 5);

        assertEquals(15, hexagon.getX());
        assertEquals(15, hexagon.getY());
    }

    @Test
    void setAndGetRadiusShouldWork() {
        hexagon.setR(10);
        assertEquals(10, hexagon.getR());
    }

    @Test
    void setAndGetBorderColorShouldWork() {
        hexagon.setColor(Color.BLUE);
        assertEquals(Color.BLUE, hexagon.getColor());
    }

    @Test
    void setAndGetInnerColorShouldWork() {
        hexagon.setInnerColor(Color.GREEN);
        assertEquals(Color.GREEN, hexagon.getInnerColor());
    }

    @Test
    void setAndGetSelectedShouldDelegateToHexagon() {
        hexagon.setSelected(true);
        assertTrue(hexagon.isSelected());

        hexagon.setSelected(false);
        assertFalse(hexagon.isSelected());
    }

    @Test
    void containsShouldReturnTrueForPointInsideHexagon() {
        // centar heksagona je (10,10), ovo je sigurno unutra
        assertTrue(hexagon.contains(10, 10));
    }

    @Test
    void containsPointShouldReturnTrue() {
        Point p = new Point(10, 10);
        assertTrue(hexagon.contains(p));
    }

    @Test
    void cloneItShouldCreateEqualButDifferentObject() {
        HexagonAdapter clone = (HexagonAdapter) hexagon.cloneIt();

        assertNotSame(hexagon, clone);
        assertEquals(hexagon.getX(), clone.getX());
        assertEquals(hexagon.getY(), clone.getY());
        assertEquals(hexagon.getR(), clone.getR());
        assertEquals(hexagon.getColor(), clone.getColor());
        assertEquals(hexagon.getInnerColor(), clone.getInnerColor());
    }
}
