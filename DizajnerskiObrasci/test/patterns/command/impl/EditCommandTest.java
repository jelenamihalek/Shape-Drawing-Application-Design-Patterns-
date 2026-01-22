package patterns.command.impl;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;

import org.junit.jupiter.api.Test;

import geometry.Circle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import patterns.adapter.HexagonAdapter;

class EditCommandTest {

    @Test
    void executeAndUnexecuteShouldEditPoint() {
        Point original = new Point(10, 10, false, Color.BLACK);
        Point edited   = new Point(20, 30, false, Color.RED);

        EditCommand cmd = new EditCommand(original, edited);

        cmd.execute();
        assertEquals(20, original.getX());
        assertEquals(30, original.getY());
        assertEquals(Color.RED, original.getColor());

        cmd.unexecute();
        assertEquals(10, original.getX());
        assertEquals(10, original.getY());
        assertEquals(Color.BLACK, original.getColor());
    }

    @Test
    void executeAndUnexecuteShouldEditLine() {
        Line original = new Line(
                new Point(0, 0),
                new Point(10, 10),
                false,
                Color.BLACK
        );

        Line edited = new Line(
                new Point(5, 5),
                new Point(20, 20),
                false,
                Color.RED
        );

        EditCommand cmd = new EditCommand(original, edited);

        cmd.execute();
        assertEquals(5, original.getStartPoint().getX());
        assertEquals(20, original.getEndPoint().getX());
        assertEquals(Color.RED, original.getColor());

        cmd.unexecute();
        assertEquals(0, original.getStartPoint().getX());
        assertEquals(10, original.getEndPoint().getX());
        assertEquals(Color.BLACK, original.getColor());
    }

    @Test
    void executeAndUnexecuteShouldEditRectangle() {
        Rectangle original = new Rectangle(
                new Point(0, 0),
                10,
                10,
                false,
                Color.BLACK,
                Color.WHITE
        );

        Rectangle edited = new Rectangle(
                new Point(5, 5),
                20,
                30,
                false,
                Color.RED,
                Color.BLUE
        );

        EditCommand cmd = new EditCommand(original, edited);

        cmd.execute();
        assertEquals(5, original.getUpperLeftPoint().getX());
        assertEquals(20, original.getWidth());
        assertEquals(Color.RED, original.getColor());
        assertEquals(Color.BLUE, original.getInnerColor());

        cmd.unexecute();
        assertEquals(0, original.getUpperLeftPoint().getX());
        assertEquals(10, original.getWidth());
        assertEquals(Color.BLACK, original.getColor());
        assertEquals(Color.WHITE, original.getInnerColor());
    }

    @Test
    void executeAndUnexecuteShouldEditCircle() {
        Circle original = new Circle(
                new Point(10, 10),
                15,
                false,
                Color.BLACK,
                Color.WHITE
        );

        Circle edited = new Circle(
                new Point(20, 20),
                25,
                false,
                Color.RED,
                Color.YELLOW
        );

        EditCommand cmd = new EditCommand(original, edited);

        cmd.execute();
        assertEquals(20, original.getCenter().getX());
        assertEquals(25, original.getRadius());
        assertEquals(Color.RED, original.getColor());

        cmd.unexecute();
        assertEquals(10, original.getCenter().getX());
        assertEquals(15, original.getRadius());
        assertEquals(Color.BLACK, original.getColor());
    }

    @Test
    void executeAndUnexecuteShouldEditDonut() {
        Donut original = new Donut(
                new Point(10, 10),
                20,
                5,
                false,
                Color.BLACK,
                Color.WHITE
        );

        Donut edited = new Donut(
                new Point(30, 30),
                40,
                10,
                false,
                Color.RED,
                Color.GREEN
        );

        EditCommand cmd = new EditCommand(original, edited);

        cmd.execute();
        assertEquals(30, original.getCenter().getX());
        assertEquals(40, original.getRadius());
        assertEquals(10, original.getInnerRadius());
        assertEquals(Color.RED, original.getColor());

        cmd.unexecute();
        assertEquals(10, original.getCenter().getX());
        assertEquals(20, original.getRadius());
        assertEquals(5, original.getInnerRadius());
        assertEquals(Color.BLACK, original.getColor());
    }

    @Test
    void executeAndUnexecuteShouldEditHexagon() {
        HexagonAdapter original = new HexagonAdapter();
        original.setX(10);
        original.setY(10);
        original.setR(20);
        original.setColor(Color.BLACK);
        original.setInnerColor(Color.WHITE);

        HexagonAdapter edited = new HexagonAdapter();
        edited.setX(50);
        edited.setY(50);
        edited.setR(40);
        edited.setColor(Color.RED);
        edited.setInnerColor(Color.BLUE);

        EditCommand cmd = new EditCommand(original, edited);

        cmd.execute();
        assertEquals(50, original.getX());
        assertEquals(40, original.getR());
        assertEquals(Color.RED, original.getColor());

        cmd.unexecute();
        assertEquals(10, original.getX());
        assertEquals(20, original.getR());
        assertEquals(Color.BLACK, original.getColor());
    }

    @Test
    void constructorShouldThrowExceptionWhenNullPassed() {
        Shape shape = new Point(0, 0);

        assertThrows(IllegalArgumentException.class,
                () -> new EditCommand(null, shape));

        assertThrows(IllegalArgumentException.class,
                () -> new EditCommand(shape, null));
    }
}

