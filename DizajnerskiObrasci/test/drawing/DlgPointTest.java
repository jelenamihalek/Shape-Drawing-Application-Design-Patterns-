package drawing;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import geometry.Point;

class DlgPointTest {

    private DlgPoint dialog;

    @BeforeEach
    void setUp() {
        dialog = new DlgPoint();
    }

    @Test
    void confirmWithValidInputShouldCreatePoint() {
        dialog.getTxtX().setText("10");
        dialog.getTxtY().setText("20");
        dialog.setEdgeColor(Color.BLACK);

        dialog.confirmForTest();

        Point point = dialog.getPoint();

        assertNotNull(point);
        assertEquals(10, point.getX());
        assertEquals(20, point.getY());
    }
    
    @Test
    void confirmShouldEditExistingPoint() {
        Point original = new Point(0, 0, false, Color.BLACK);
        dialog.setPoint(original);

        dialog.getTxtX().setText("5");
        dialog.getTxtY().setText("7");
        dialog.setEdgeColor(Color.RED);

        dialog.confirmForTest();

        Point result = dialog.getPoint();

        assertNotNull(result);
        assertEquals(5, result.getX());
        assertEquals(7, result.getY());
        assertEquals(Color.RED, result.getColor());
    }

    @Test
    void confirmWithNegativeXShouldNotCreatePoint() {
        dialog.getTxtX().setText("-5");
        dialog.getTxtY().setText("10");

        dialog.confirmForTest();

        assertNull(dialog.getPoint());
    }

    @Test
    void confirmWithNegativeYShouldNotCreatePoint() {
        dialog.getTxtX().setText("10");
        dialog.getTxtY().setText("-3");

        dialog.confirmForTest();

        assertNull(dialog.getPoint());
    }

    @Test
    void confirmWithNonNumericInputShouldNotCreatePoint() {
        dialog.getTxtX().setText("abc");
        dialog.getTxtY().setText("10");

        dialog.confirmForTest();

        assertNull(dialog.getPoint());
    }

    @Test
    void setPointShouldPopulateFields() {
        Point p = new Point(15, 25, false, Color.RED);

        dialog.setPoint(p);

        assertEquals("15", dialog.getTxtX().getText());
        assertEquals("25", dialog.getTxtY().getText());
    }
}
