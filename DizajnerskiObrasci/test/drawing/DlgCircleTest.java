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

    // ===================== VALIDATION TESTS =====================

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

    // ===================== CIRCLE CREATION TEST =====================

    @Test
    void confirmShouldCreateCircleWhenInputIsValid() {
        dialog.setColors(Color.BLACK, Color.RED);

        dialog.getTxtX().setText("10");
        dialog.getTxtY().setText("20");
        dialog.getTxtRadius().setText("5");

        dialog.onConfirm();

        Circle result = dialog.getCircle();

        assertNotNull(result);
        assertEquals(10, result.getCenter().getX());
        assertEquals(20, result.getCenter().getY());
        assertEquals(5, result.getRadius());
        assertEquals(Color.BLACK, result.getColor());
        assertEquals(Color.RED, result.getInnerColor());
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

