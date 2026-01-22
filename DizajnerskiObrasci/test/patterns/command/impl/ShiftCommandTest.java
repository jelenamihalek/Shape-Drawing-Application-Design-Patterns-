package patterns.command.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import mvc.MvcModel;

class ShiftCommandTest {

    private MvcModel model;
    private Shape shape1;
    private Shape shape2;
    private Shape shape3;

    @BeforeEach
    void setUp() {
        model = new MvcModel();

        shape1 = new Rectangle(new Point(0, 0), 10, 10, false, Color.BLACK, Color.WHITE);
        shape2 = new Rectangle(new Point(10, 10), 10, 10, false, Color.BLACK, Color.WHITE);
        shape3 = new Rectangle(new Point(20, 20), 10, 10, false, Color.BLACK, Color.WHITE);

        model.addShape(shape1);
        model.addShape(shape2);
        model.addShape(shape3);
    }

    @Test
    void shiftUpShouldMoveShapeOnePositionUp() {
        ShiftCommand cmd = new ShiftCommand(shape1, model, 1);

        cmd.execute();
        assertSame(shape2, model.getShape(0));
        assertSame(shape1, model.getShape(1));

        cmd.unexecute();
        assertSame(shape1, model.getShape(0));
        assertSame(shape2, model.getShape(1));
    }

    @Test
    void shiftDownShouldMoveShapeOnePositionDown() {
        ShiftCommand cmd = new ShiftCommand(shape3, model, 2);

        cmd.execute();
        assertSame(shape3, model.getShape(1));
        assertSame(shape2, model.getShape(2));

        cmd.unexecute();
        assertSame(shape2, model.getShape(1));
        assertSame(shape3, model.getShape(2));
    }

    @Test
    void shiftTopShouldMoveShapeToTop() {
        ShiftCommand cmd = new ShiftCommand(shape1, model, 3);

        cmd.execute();
        assertSame(shape1, model.getShape(2));

        cmd.unexecute();
        assertSame(shape1, model.getShape(0));
    }

    @Test
    void shiftBottomShouldMoveShapeToBottom() {
        ShiftCommand cmd = new ShiftCommand(shape3, model, 4);

        cmd.execute();
        assertSame(shape3, model.getShape(0));

        cmd.unexecute();
        assertSame(shape3, model.getShape(2));
    }

    @Test
    void shiftUpOnLastElementShouldDoNothing() {
        ShiftCommand cmd = new ShiftCommand(shape3, model, 1);

        cmd.execute();

        assertSame(shape3, model.getShape(2));
    }

    @Test
    void shiftDownOnFirstElementShouldDoNothing() {
        ShiftCommand cmd = new ShiftCommand(shape1, model, 2);

        cmd.execute();

        assertSame(shape1, model.getShape(0));
    }
}
