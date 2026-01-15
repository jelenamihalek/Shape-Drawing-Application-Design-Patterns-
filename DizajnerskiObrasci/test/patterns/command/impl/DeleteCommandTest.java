package patterns.command.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import mvc.MvcModel;

class DeleteCommandTest {

    private MvcModel model;
    private Shape rect1;
    private Shape rect2;
    private Shape rect3;
    private List<Shape> shapes;

    @BeforeEach
    void setUp() {
        model = new MvcModel();

        rect1 = new Rectangle(new Point(0, 0), 10, 10, true, Color.BLACK, Color.RED);
        rect2 = new Rectangle(new Point(20, 20), 10, 10, false, Color.BLACK, Color.RED);
        rect3 = new Rectangle(new Point(40, 40), 10, 10, true, Color.BLACK, Color.RED);

        model.addShape(rect1);
        model.addShape(rect2);
        model.addShape(rect3);

        shapes = model.getShapes();
    }

    @Test
    void executeShouldRemoveOnlySelectedShapes() {
        DeleteCommand command = new DeleteCommand(shapes, model);

        command.execute();

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShapes().contains(rect2));
        assertFalse(model.getShapes().contains(rect1));
        assertFalse(model.getShapes().contains(rect3));
    }

    @Test
    void unexecuteShouldRestoreDeletedShapesOnOriginalPositions() {
        DeleteCommand command = new DeleteCommand(shapes, model);

        command.execute();
        command.unexecute();

        assertEquals(3, model.getShapes().size());
        assertEquals(rect1, model.getShape(0));
        assertEquals(rect2, model.getShape(1));
        assertEquals(rect3, model.getShape(2));
    }
}
