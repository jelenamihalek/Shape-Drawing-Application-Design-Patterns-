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
    void addShapeShouldIncreaseCollectionSize() {
        Shape rect4 = new Rectangle(new Point(60, 60), 10, 10);

        model.addShape(rect4);

        assertEquals(4, model.getShapes().size());
    }

    @Test
    void getShapeShouldReturnCorrectShape() {
        assertEquals(rect2, model.getShape(1));
    }

    @Test
    void removeShapeShouldRemoveShapeFromCollection() {
        model.removeShape(rect2);

        assertEquals(2, model.getShapes().size());
        assertFalse(model.getShapes().contains(rect2));
    }

    @Test
    void setShapeShouldReplaceShapeAtIndex() {
        Shape newRect = new Rectangle(new Point(100, 100), 5, 5);

        model.setShape(1, newRect);

        assertEquals(newRect, model.getShape(1));
    }

    @Test
    void removeSelectedShouldRemoveOnlySelectedShapes() {
        rect1.setSelected(true);
        rect3.setSelected(true);

        model.removeSelected();

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShapes().contains(rect2));
    }

    @Test
    void deselectShouldUnselectAllShapes() {
        rect1.setSelected(true);
        rect2.setSelected(true);

        model.deselect();

        assertFalse(rect1.isSelected());
        assertFalse(rect2.isSelected());
    }

    @Test
    void selectShouldSelectTopMostShapeContainingPoint() {
        // point (5,5) je u rect1
        model.select(new Point(5, 5));

        assertTrue(rect1.isSelected());
        assertEquals(0, model.getSelected());
    }

    @Test
    void getSelectedShouldReturnIndexOfSelectedShape() {
        rect2.setSelected(true);

        assertEquals(1, model.getSelected());
    }

    @Test
    void getSelectedShouldReturnMinusOneIfNoneSelected() {
        assertEquals(-1, model.getSelected());
    }

    @Test
    void getSelectedShapeShouldReturnSelectedShape() {
        rect3.setSelected(true);

        assertEquals(rect3, model.getSelectedShape());
    }

    @Test
    void isEmptyShouldReturnFalseWhenModelHasShapes() {
        assertFalse(model.isEmpty());
    }

    @Test
    void rotatePositionsShouldSwapTwoShapes() {
        model.rotatePositions(0, 2);

        assertEquals(rect3, model.getShape(0));
        assertEquals(rect1, model.getShape(2));
    }

    @Test
    void putOnPositionFromShouldMoveShape() {
        model.putOnPositionFrom(0, 2);

        assertEquals(rect2, model.getShape(0));
        assertEquals(rect3, model.getShape(1));
        assertEquals(rect1, model.getShape(2));
    }

    @Test
    void setSelectedShouldSelectShape() {
        model.setSelected(rect2);

        assertTrue(rect2.isSelected());
    }

    @Test
    void setUnselectedShouldUnselectShape() {
        rect2.setSelected(true);

        model.setUnselected(rect2);

        assertFalse(rect2.isSelected());
    }

    @Test
    void getSelectedNumberShouldReturnCorrectCount() {
        rect1.setSelected(true);
        rect3.setSelected(true);

        assertEquals(2, model.getSelectedNumber());
    }

    @Test
    void getIndexShouldReturnCorrectIndex() {
        assertEquals(1, model.getIndex(rect2));
    }
}
