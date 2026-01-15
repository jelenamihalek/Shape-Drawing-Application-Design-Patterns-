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
    private Shape s1;
    private Shape s2;
    private Shape s3;

    @BeforeEach
    void setUp() {
        model = new MvcModel();

        s1 = new Rectangle(new Point(0, 0), 10, 10, false, Color.BLACK, Color.WHITE);
        s2 = new Rectangle(new Point(10, 10), 10, 10, false, Color.BLACK, Color.WHITE);
        s3 = new Rectangle(new Point(20, 20), 10, 10, false, Color.BLACK, Color.WHITE);

        model.addShape(s1);
        model.addShape(s2);
        model.addShape(s3);
    }

    @Test
    void shiftUpShouldSwapWithNext() {
        ShiftCommand cmd = new ShiftCommand(0, model, 1);

        cmd.execute();
        assertSame(s2, model.getShape(0));
        assertSame(s1, model.getShape(1));

        cmd.unexecute();
        assertSame(s1, model.getShape(0));
        assertSame(s2, model.getShape(1));
    }

    @Test
    void shiftDownShouldSwapWithPrevious() {
        ShiftCommand cmd = new ShiftCommand(2, model, 2);

        cmd.execute();
        assertSame(s3, model.getShape(1));
        assertSame(s2, model.getShape(2));

        cmd.unexecute();
        assertSame(s2, model.getShape(1));
        assertSame(s3, model.getShape(2));
    }

    @Test
    void shiftTopShouldMoveToEnd() {
        ShiftCommand cmd = new ShiftCommand(0, model, 3);

        cmd.execute();
        assertSame(s1, model.getShape(2));

        cmd.unexecute();
        assertSame(s1, model.getShape(0));
    }

    @Test
    void shiftBottomShouldMoveToStart() {
        ShiftCommand cmd = new ShiftCommand(2, model, 4);

        cmd.execute();
        assertSame(s3, model.getShape(0));

        cmd.unexecute();
        assertSame(s3, model.getShape(2));
    }
}
