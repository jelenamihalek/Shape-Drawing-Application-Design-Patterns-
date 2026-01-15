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

class UnselectCommandTest {

    private MvcModel model;
    private Shape rect1;
    private Shape rect2;
    private Shape rect3;
    private List<Shape> selectedShapes;

    @BeforeEach
    void setUp() {
        model = new MvcModel();

        rect1 = new Rectangle(new Point(0, 0), 10, 10, true, Color.BLACK, Color.RED);
        rect2 = new Rectangle(new Point(20, 20), 10, 10, true, Color.BLACK, Color.RED);
        rect3 = new Rectangle(new Point(40, 40), 10, 10, false, Color.BLACK, Color.RED);

        model.addShape(rect1);
        model.addShape(rect2);
        model.addShape(rect3);

        selectedShapes = new ArrayList<>();
        selectedShapes.add(rect1);
        selectedShapes.add(rect2);
    }

    @Test
    void executeShouldUnselectAllGivenShapes() {
        UnselectCommand command = new UnselectCommand(selectedShapes, model);

        command.execute();

        assertFalse(rect1.isSelected());
        assertFalse(rect2.isSelected());
        assertFalse(rect3.isSelected()); 
    }

    @Test
    void unexecuteShouldSelectAllGivenShapesAgain() {
        UnselectCommand command = new UnselectCommand(selectedShapes, model);

        command.execute();
        command.unexecute();

        assertTrue(rect1.isSelected());
        assertTrue(rect2.isSelected());
        assertFalse(rect3.isSelected());
    }
}
