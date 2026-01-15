package drawing;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import geometry.Donut;

class DlgDonutTest {

    private DlgDonut dialog;

    @BeforeEach
    void setUp() {
        dialog = new DlgDonut();
        dialog.setColors(Color.BLACK, Color.RED);
    }

    @Test
    void isInputValid_ShouldReturnTrue_ForValidInput() {
        boolean result = dialog.isInputValid(10, 20, 30, 10);
        assertTrue(result);
    }

    @Test
    void isInputValid_ShouldReturnFalse_WhenInnerRadiusIsGreaterOrEqual() {
        assertFalse(dialog.isInputValid(10, 20, 30, 30));
        assertFalse(dialog.isInputValid(10, 20, 30, 40));
    }

    @Test
    void isInputValid_ShouldReturnFalse_ForNegativeValues() {
        assertFalse(dialog.isInputValid(-1, 10, 20, 5));
        assertFalse(dialog.isInputValid(10, -1, 20, 5));
        assertFalse(dialog.isInputValid(10, 10, -1, 5));
        assertFalse(dialog.isInputValid(10, 10, 20, -1));
    }

    @Test
    void onConfirm_ShouldCreateDonut_WhenInputIsValid() {
        dialog.setInputValues("10", "20", "30", "10");

        dialog.onConfirm();

        Donut donut = dialog.getDonut();

        assertNotNull(donut);
        assertEquals(10, donut.getCenter().getX());
        assertEquals(20, donut.getCenter().getY());
        assertEquals(30, donut.getRadius());
        assertEquals(10, donut.getInnerRadius());
        assertEquals(Color.BLACK, donut.getColor());
        assertEquals(Color.RED, donut.getInnerColor());
    }

    @Test
    void onConfirm_ShouldNotCreateDonut_WhenInputIsInvalid() {
        dialog.setInputValues("10", "20", "10", "20"); // inner >= radius

        dialog.onConfirm();

        assertNull(dialog.getDonut());
    }

    @Test
    void onConfirm_ShouldNotCreateDonut_WhenInputIsNotNumeric() {
        dialog.setInputValues("a", "20", "30", "10");

        dialog.onConfirm();

        assertNull(dialog.getDonut());
    }
}
