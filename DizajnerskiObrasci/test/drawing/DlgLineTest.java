package drawing;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import geometry.Line;

class DlgLineTest {

    private DlgLine dialog;

    @BeforeEach
    void setUp() {
        dialog = new DlgLine();
    }

    @Test
    void confirmWithValidInputShouldCreateLine() {
        dialog.getTxtFirstX().setText("10");
        dialog.getTxtFirstY().setText("20");
        dialog.getTxtSecondX().setText("30");
        dialog.getTxtSecondY().setText("40");

        dialog.onConfirm();

        Line line = dialog.getLine();

        assertNotNull(line);
        assertEquals(10, line.getStartPoint().getX());
        assertEquals(20, line.getStartPoint().getY());
        assertEquals(30, line.getEndPoint().getX());
        assertEquals(40, line.getEndPoint().getY());
    }

    @Test
    void confirmWithNegativeValuesShouldNotCreateLine() {
        dialog.getTxtFirstX().setText("-1");
        dialog.getTxtFirstY().setText("10");
        dialog.getTxtSecondX().setText("20");
        dialog.getTxtSecondY().setText("30");

        dialog.onConfirm();

        assertNull(dialog.getLine());
    }

    @Test
    void confirmWithNonNumericInputShouldNotCreateLine() {
        dialog.getTxtFirstX().setText("a");
        dialog.getTxtFirstY().setText("10");
        dialog.getTxtSecondX().setText("20");
        dialog.getTxtSecondY().setText("30");

        dialog.onConfirm();

        assertNull(dialog.getLine());
    }
}
