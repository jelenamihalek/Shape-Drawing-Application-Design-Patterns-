package drawing;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import geometry.Rectangle;

class DlgRectangleTest {

    private DlgRectangle dialog;

    @BeforeEach
    void setUp() {
        dialog = new DlgRectangle();
        dialog.setColors(Color.BLACK, Color.WHITE);
    }

    @Test
    void confirmWithValidInputShouldCreateRectangle() {
        // arrange
        dialog.getTxtX().setText("10");
        dialog.getTxtY().setText("20");
        dialog.getTxtWidth().setText("30");
        dialog.getTxtHeight().setText("40");

        // act
        dialog.confirmForTest();

        // assert
        Rectangle rectangle = dialog.getRectangle();
        assertNotNull(rectangle);

        assertEquals(10, rectangle.getUpperLeftPoint().getX());
        assertEquals(20, rectangle.getUpperLeftPoint().getY());
        assertEquals(30, rectangle.getWidth());
        assertEquals(40, rectangle.getHeight());
        assertEquals(Color.BLACK, rectangle.getColor());
        assertEquals(Color.WHITE, rectangle.getInnerColor());
    }

    @Test
    void confirmWithNegativeXShouldNotCreateRectangle() {
        dialog.getTxtX().setText("-1");
        dialog.getTxtY().setText("10");
        dialog.getTxtWidth().setText("20");
        dialog.getTxtHeight().setText("30");

        dialog.confirmForTest();

        assertNull(dialog.getRectangle());
    }

    @Test
    void confirmWithZeroWidthShouldNotCreateRectangle() {
        dialog.getTxtX().setText("10");
        dialog.getTxtY().setText("10");
        dialog.getTxtWidth().setText("0");
        dialog.getTxtHeight().setText("30");

        dialog.confirmForTest();

        assertNull(dialog.getRectangle());
    }

    @Test
    void confirmWithZeroHeightShouldNotCreateRectangle() {
        dialog.getTxtX().setText("10");
        dialog.getTxtY().setText("10");
        dialog.getTxtWidth().setText("30");
        dialog.getTxtHeight().setText("0");

        dialog.confirmForTest();

        assertNull(dialog.getRectangle());
    }

    @Test
    void confirmWithNonNumericInputShouldNotCreateRectangle() {
        dialog.getTxtX().setText("a");
        dialog.getTxtY().setText("10");
        dialog.getTxtWidth().setText("30");
        dialog.getTxtHeight().setText("40");

        dialog.confirmForTest();

        assertNull(dialog.getRectangle());
    }
}
