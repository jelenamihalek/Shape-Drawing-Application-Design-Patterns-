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

        dialog.setPoint(new Point(0, 0, false, Color.BLACK)); // da bi boja bila postavljena
        dialog.confirmForTest();

        Point p = dialog.getPoint();

        assertNotNull(p);
        assertEquals(10, p.getX());
        assertEquals(20, p.getY());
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
