package mvc;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;

class MvcModelTest {

    private MvcModel model;
    private Shape rect1;
    private Shape rect2;
    private Shape rect3;

    @BeforeEach
    void setUp() {
        model = new MvcModel();

        rect1 = new Rectangle(new Point(0, 0), 10, 10, false, Color.BLACK, Color.RED);
        rect2 = new Rectangle(new Point(20, 20), 10, 10, false, Color.BLACK, Color.RED);
        rect3 = new Rectangle(new Point(40, 40), 10, 10, false, Color.BLACK, Color.RED);

        model.addShape(rect1);
        model.addShape(rect2);
        model.addShape(rect3);
    }

    @Test
    void addShape_shouldIncreaseCollectionSize() {
        Shape rect4 = new Rectangle(new Point(60, 60), 10, 10);

        model.addShape(rect4);

        assertEquals(4, model.getShapes().size());
    }

    @Test
    void getShape_shouldReturnCorrectShape() {
        assertEquals(rect2, model.getShape(1));
    }

    @Test
    void removeShape_shouldRemoveShapeFromCollection() {
        model.removeShape(rect2);

        assertEquals(2, model.getShapes().size());
        assertFalse(model.getShapes().contains(rect2));
    }

    @Test
    void setShape_shouldReplaceShapeAtIndex() {
        Shape newRect = new Rectangle(new Point(100, 100), 5, 5);

        model.setShape(1, newRect);

        assertEquals(newRect, model.getShape(1));
    }

    @Test
    void select_shouldSelectTopMostShapeContainingPoint() {
        model.select(new Point(5, 5));

        assertTrue(rect1.isSelected());
        assertEquals(0, model.getSelectedIndex());
    }

    @Test
    void getSelectedIndex_shouldReturnIndexOfSelectedShape() {
        rect2.setSelected(true);

        assertEquals(1, model.getSelectedIndex());
    }

    @Test
    void getSelectedIndex_shouldReturnMinusOneWhenNothingSelected() {
        assertEquals(-1, model.getSelectedIndex());
    }

    @Test
    void getSelectedShape_shouldReturnSelectedShape() {
        rect3.setSelected(true);

        assertEquals(rect3, model.getSelectedShape());
    }

    @Test
    void getSelectedCount_shouldReturnCorrectNumber() {
        rect1.setSelected(true);
        rect3.setSelected(true);

        assertEquals(2, model.getSelectedCount());
    }

    @Test
    void removeSelected_shouldRemoveOnlySelectedShapes() {
        rect1.setSelected(true);
        rect3.setSelected(true);

        model.removeSelected();

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShapes().contains(rect2));
    }

    @Test
    void selectShape_shouldMarkShapeAsSelected() {
        model.selectShape(rect2);

        assertTrue(rect2.isSelected());
    }

    @Test
    void deselectShape_shouldUnselectShape() {
        rect2.setSelected(true);

        model.deselectShape(rect2);

        assertFalse(rect2.isSelected());
    }

    @Test
    void swapPositions_shouldSwapTwoShapes() {
        model.swapPositions(0, 2);

        assertEquals(rect3, model.getShape(0));
        assertEquals(rect1, model.getShape(2));
    }

    @Test
    void moveShape_shouldMoveShapeToNewPosition() {
        model.moveShape(0, 2);

        assertEquals(rect2, model.getShape(0));
        assertEquals(rect3, model.getShape(1));
        assertEquals(rect1, model.getShape(2));
    }

    @Test
    void isEmpty_shouldReturnFalseWhenShapesExist() {
        assertFalse(model.isEmpty());
    }

    @Test
    void getIndex_shouldReturnCorrectIndex() {
        assertEquals(1, model.getIndex(rect2));
    }
}

