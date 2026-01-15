package patterns.command.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import mvc.MvcModel;

class DrawCommandTest {

    private MvcModel model;
    private Shape rectangle;
    private DrawCommand command;

    @BeforeEach
    void setUp() {
        model = new MvcModel();
        rectangle = new Rectangle(new Point(10, 10), 20, 10, false, Color.BLACK, Color.RED);
        command = new DrawCommand(rectangle, model);
    }

    @Test
    void executeShouldAddShapeToModel() {
        command.execute();

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShapes().contains(rectangle));
    }

    @Test
    void unexecuteShouldRemoveShapeFromModel() {
        command.execute();
        command.unexecute();

        assertEquals(0, model.getShapes().size());
        assertFalse(model.getShapes().contains(rectangle));
    }
}
