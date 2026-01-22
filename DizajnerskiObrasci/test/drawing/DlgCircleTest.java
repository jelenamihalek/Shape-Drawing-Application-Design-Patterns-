package drawing;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import geometry.Circle;

class DlgCircleTest {

    private DlgCircle dialog;

    @BeforeEach
    void setUp() {
        dialog = new DlgCircle();
    }

    @Test
    void inputShouldBeValidWhenValuesAreCorrect() {
        assertTrue(dialog.isInputValid(10, 20, 5));
    }

    @Test
    void inputShouldBeInvalidWhenXIsNegative() {
        assertFalse(dialog.isInputValid(-1, 20, 5));
    }

    @Test
    void inputShouldBeInvalidWhenYIsNegative() {
        assertFalse(dialog.isInputValid(10, -5, 5));
    }

    @Test
    void inputShouldBeInvalidWhenRadiusIsZero() {
        assertFalse(dialog.isInputValid(10, 20, 0));
    }

    @Test
    void confirmShouldCreateCircleWhenInputIsValid() {
        dialog.setColors(Color.BLACK, Color.RED);

        dialog.getTxtX().setText("10");
        dialog.getTxtY().setText("20");
        dialog.getTxtRadius().setText("5");

        dialog.onConfirm();

        Circle circle = dialog.getCircle();

        assertNotNull(circle);
        assertEquals(10, circle.getCenter().getX());
        assertEquals(20, circle.getCenter().getY());
        assertEquals(5, circle.getRadius());
        assertEquals(Color.BLACK, circle.getColor());
        assertEquals(Color.RED, circle.getInnerColor());
    }

    @Test
    void confirmShouldNotCreateCircleWhenInputIsInvalid() {
        dialog.setColors(Color.BLACK, Color.RED);

        dialog.getTxtX().setText("-10");
        dialog.getTxtY().setText("20");
        dialog.getTxtRadius().setText("5");

        dialog.onConfirm();

        assertNull(dialog.getCircle());
    }
}

