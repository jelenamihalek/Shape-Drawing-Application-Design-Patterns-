package patterns.command.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import mvc.MvcModel;

class SelectCommandTest {

    private MvcModel model;
    private Shape rectangle;
    private SelectCommand command;

    @BeforeEach
    void setUp() {
        model = new MvcModel();
        rectangle = new Rectangle(new Point(10, 10), 20, 10, false, Color.BLACK, Color.RED);
        model.addShape(rectangle);

        command = new SelectCommand(rectangle, model);
    }

    @Test
    void executeShouldSelectShape() {
        command.execute();

        assertTrue(rectangle.isSelected());
    }

    @Test
    void unexecuteShouldUnselectShape() {
        command.execute();
        command.unexecute();

        assertFalse(rectangle.isSelected());
    }
}
