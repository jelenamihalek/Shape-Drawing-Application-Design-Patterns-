package drawing;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import patterns.adapter.HexagonAdapter;

class DlgHexTest {

    private DlgHex dialog;

    @BeforeEach
    void setUp() {
        dialog = new DlgHex();
    }

    @Test
    void validInputShouldCreateHexagon() {
        dialog.getTxtX().setText("10");
        dialog.getTxtY().setText("20");
        dialog.getTxtRadius().setText("30");

        dialog.setColors(Color.BLACK, Color.RED);

        dialog.confirmForTest();

        HexagonAdapter hex = dialog.getHexagon();

        assertNotNull(hex);
        assertEquals(10, hex.getX());
        assertEquals(20, hex.getY());
        assertEquals(30, hex.getR());
        assertEquals(Color.BLACK, hex.getColor());
        assertEquals(Color.RED, hex.getInnerColor());
    }

    @Test
    void negativeCoordinatesShouldNotCreateHexagon() {
        dialog.getTxtX().setText("-5");
        dialog.getTxtY().setText("10");
        dialog.getTxtRadius().setText("20");

        dialog.setColors(Color.BLACK, Color.RED);

        dialog.confirmForTest();

        assertNull(dialog.getHexagon());
    }

    @Test
    void zeroRadiusShouldNotCreateHexagon() {
        dialog.getTxtX().setText("10");
        dialog.getTxtY().setText("10");
        dialog.getTxtRadius().setText("0");

        dialog.setColors(Color.BLACK, Color.RED);

        dialog.confirmForTest();

        assertNull(dialog.getHexagon());
    }

    @Test
    void missingColorsShouldNotCreateHexagon() {
        dialog.getTxtX().setText("10");
        dialog.getTxtY().setText("10");
        dialog.getTxtRadius().setText("10");

        dialog.confirmForTest();

        assertNull(dialog.getHexagon());
    }

    @Test
    void emptyFieldsShouldNotCreateHexagon() {
        dialog.getTxtX().setText("");
        dialog.getTxtY().setText("");
        dialog.getTxtRadius().setText("");

        dialog.confirmForTest();

        assertNull(dialog.getHexagon());
    }
}

