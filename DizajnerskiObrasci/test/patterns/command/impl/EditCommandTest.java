package patterns.command.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.Test;

import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;

class EditCommandTest {

    @Test
    void executeAndUnexecuteShouldWorkForPoint() {
        // original point
        Point original = new Point(10, 10, false, Color.BLACK);

        // updated point
        Point updated = new Point(20, 30, false, Color.RED);

        EditCommand command = new EditCommand(original, updated);

        // execute edit
        command.execute();
        assertEquals(20, original.getX());
        assertEquals(30, original.getY());
        assertEquals(Color.RED, original.getColor());

        // undo edit
        command.unexecute();
        assertEquals(10, original.getX());
        assertEquals(10, original.getY());
        assertEquals(Color.BLACK, original.getColor());
    }

    @Test
    void executeAndUnexecuteShouldWorkForRectangle() {
        Rectangle original = new Rectangle(
                new Point(0, 0),
                10,
                20,
                false,
                Color.BLACK,
                Color.WHITE
        );

        Rectangle updated = new Rectangle(
                new Point(50, 50),
                30,
                40,
                false,
                Color.BLUE,
                Color.RED
        );

        EditCommand command = new EditCommand(original, updated);

        // execute
        command.execute();
        assertEquals(50, original.getUpperLeftPoint().getX());
        assertEquals(50, original.getUpperLeftPoint().getY());
        assertEquals(30, original.getWidth());
        assertEquals(40, original.getHeight());
        assertEquals(Color.BLUE, original.getColor());
        assertEquals(Color.RED, original.getInnerColor());

        // undo
        command.unexecute();
        assertEquals(0, original.getUpperLeftPoint().getX());
        assertEquals(0, original.getUpperLeftPoint().getY());
        assertEquals(10, original.getWidth());
        assertEquals(20, original.getHeight());
        assertEquals(Color.BLACK, original.getColor());
        assertEquals(Color.WHITE, original.getInnerColor());
    }
}
