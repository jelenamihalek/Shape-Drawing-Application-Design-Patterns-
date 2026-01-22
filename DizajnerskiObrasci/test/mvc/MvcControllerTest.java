package mvc;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;
import java.awt.event.MouseEvent;

import javax.swing.DefaultListModel;
import javax.swing.JToggleButton;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import geometry.Circle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import patterns.adapter.HexagonAdapter;
import patterns.command.impl.DrawCommand;
import patterns.observer.Observer;

class MvcControllerTest {

    private MvcController controller;
    private MvcModel model;
    private TestFrame frame;
    private TestObserver observer;

    @BeforeEach
    void setUp() {
        controller = new MvcController();
        model = new MvcModel();
        frame = new TestFrame();
        observer = new TestObserver();

        controller.setModel(model);
        controller.setFrame(frame);
        controller.registerObserver(observer);
    }

    @Test
    void executeRegularCommandShouldAddShape() {
        Shape rectangle = new Rectangle(new Point(10, 10), 20, 20, false, Color.BLACK, Color.RED);

        controller.executeRegularCommand(new DrawCommand(rectangle, model));

        assertEquals(1, model.getShapes().size());
        assertTrue(observer.notified);
    }

    @Test
    void mouseClickedShouldDrawPoint() {
        frame.pointSelected.setSelected(true);

        MouseEvent event = new MouseEvent(
            frame.getView(), 0, 0, 0, 15, 15, 1, false
        );

        controller.mouseClicked(event);

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShape(0) instanceof Point);
    }

    @Test
    void mouseClickedShouldDrawLineAfterTwoClicks() {
        frame.lineSelected.setSelected(true);

        MouseEvent e1 = new MouseEvent(frame.getView(), 0, 0, 0, 10, 10, 1, false);
        MouseEvent e2 = new MouseEvent(frame.getView(), 0, 0, 0, 50, 50, 1, false);

        controller.mouseClicked(e1);
        controller.mouseClicked(e2);

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShape(0) instanceof Line);
    }

    @Test
    void mouseClickedShouldDrawRectangle() {
        frame.rectangleSelected.setSelected(true);

        MouseEvent event = new MouseEvent(
            frame.getView(), 0, 0, 0, 20, 20, 1, false
        );

        controller.mouseClicked(event);

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShape(0) instanceof Rectangle);
    }

    @Test
    void mouseClickedShouldDrawCircle() {
        frame.circleSelected.setSelected(true);

        MouseEvent event = new MouseEvent(
            frame.getView(), 0, 0, 0, 30, 30, 1, false
        );

        controller.mouseClicked(event);

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShape(0) instanceof Circle);
    }

    @Test
    void mouseClickedShouldDrawDonut() {
        frame.donutSelected.setSelected(true);

        MouseEvent event = new MouseEvent(
            frame.getView(), 0, 0, 0, 40, 40, 1, false
        );

        controller.mouseClicked(event);

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShape(0) instanceof Donut);
    }

    @Test
    void mouseClickedShouldDrawHexagon() {
        frame.hexSelected.setSelected(true);

        MouseEvent event = new MouseEvent(
            frame.getView(), 0, 0, 0, 60, 60, 1, false
        );

        controller.mouseClicked(event);

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShape(0) instanceof HexagonAdapter);
    }

    @Test
    void mouseClickedShouldSelectShape() {
        Shape rectangle = new Rectangle(new Point(0, 0), 50, 50, false, Color.BLACK, Color.RED);
        model.addShape(rectangle);

        frame.selectSelected.setSelected(true);

        MouseEvent event = new MouseEvent(
            frame.getView(), 0, 0, 0, 10, 10, 1, false
        );

        controller.mouseClicked(event);

        assertTrue(rectangle.isSelected());
    }

    @Test
    void mouseClickedOutsideShapeShouldUnselectAll() {
        Shape rectangle = new Rectangle(new Point(0, 0), 10, 10);
        model.addShape(rectangle);
        rectangle.setSelected(true);

        frame.selectSelected.setSelected(true);

        MouseEvent event = new MouseEvent(
            frame.getView(), 0, 0, 0, 200, 200, 1, false
        );

        controller.mouseClicked(event);

        assertFalse(rectangle.isSelected());
    }

    @Test
    void editShouldDoNothingWhenNothingIsSelected() {
        Shape rectangle = new Rectangle(new Point(0, 0), 10, 10);
        model.addShape(rectangle);

        controller.edit();

        assertEquals(1, model.getShapes().size());
        assertFalse(rectangle.isSelected());
    }

    @Test
    void editPointShouldNotCrashWhenDialogIsCancelled() {
        Point point = new Point(10, 10);
        model.addShape(point);
        point.setSelected(true);

        assertDoesNotThrow(() -> controller.edit());
        assertEquals(1, model.getShapes().size());
    }

    @Test
    void editRectangleShouldNotCrashWhenDialogIsCancelled() {
        Rectangle rectangle = new Rectangle(new Point(0, 0), 10, 10);
        model.addShape(rectangle);
        rectangle.setSelected(true);

        assertDoesNotThrow(() -> controller.edit());
        assertEquals(1, model.getShapes().size());
    }

    @Test
    void editCircleShouldNotCrashWhenDialogIsCancelled() {
        Circle circle = new Circle(new Point(0, 0), 10);
        model.addShape(circle);
        circle.setSelected(true);

        assertDoesNotThrow(() -> controller.edit());
        assertEquals(1, model.getShapes().size());
    }

    @Test
    void editDonutShouldNotCrashWhenDialogIsCancelled() {
        Donut donut = new Donut(new Point(0, 0), 20, 10);
        model.addShape(donut);
        donut.setSelected(true);

        assertDoesNotThrow(() -> controller.edit());
        assertEquals(1, model.getShapes().size());
    }
    
    
    @Test
    void executeEditShouldDoNothingWhenEditedIsNull() {
        Point original = new Point(10, 10);
        model.addShape(original);

        controller.executeEdit(original, null, "Point");

        assertEquals(1, model.getShapes().size());
        assertTrue(frame.getLogContainer().isEmpty());
    }
    
    @Test
    void nextCommandShouldParseDrawLine() {
        controller.getFileContent().add(
            "1. Draw Line - 10,10,30,30,0"
        );

        controller.nextCommand();

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShape(0) instanceof Line);
    }
    
    @Test
    void nextCommandShouldParseShiftUp() {
        Shape rectangle1 = new Rectangle(new Point(0, 0), 10, 10);
        Shape rectangle2 = new Rectangle(new Point(20, 20), 10, 10);

        model.addShape(rectangle1);
        model.addShape(rectangle2);

        controller.getFileContent().add("1. Shift up from 1");

        controller.nextCommand();

        assertEquals(rectangle2, model.getShape(0));
    }
    @Test
    void nextCommandShouldHandleUndo() {
        Shape rectangle = new Rectangle(new Point(0, 0), 10, 10);
        controller.executeRegularCommand(new DrawCommand(rectangle, model));

        controller.getFileContent().add("1. Undo");

        controller.nextCommand();

        assertEquals(0, model.getShapes().size());
    }
    
    @Test
    void nextCommandShouldHandleRedo() {
        Shape rectangle = new Rectangle(new Point(0, 0), 10, 10);
        controller.executeRegularCommand(new DrawCommand(rectangle, model));
        controller.undo();

        controller.getFileContent().add("1. Redo");

        controller.nextCommand();

        assertEquals(1, model.getShapes().size());
    }
    
    @Test
    void deleteShouldDoNothingWhenNothingSelected() {
        Shape rectangle = new Rectangle(new Point(0, 0), 10, 10);
        model.addShape(rectangle);

        controller.delete();

        assertEquals(1, model.getShapes().size());
    }
    
    @Test
    void notifyObserverShouldSendStateFlags() {
        controller.notifyObserver();

        assertTrue(observer.notified);
    }

    @Test
    void executeEditShouldReplaceOriginalShape() {
    	Point original = new Point(10, 10, false, Color.BLACK);
    	Point edited   = new Point(20, 20, false, Color.RED);


        model.addShape(original);

        controller.executeEdit(original, edited, "Point");

        assertEquals(1, model.getShapes().size());
        assertEquals(edited.getX(), ((Point) model.getShape(0)).getX());
        assertFalse(frame.getLogContainer().isEmpty());
    }

    @Test
    void shiftUpShouldMoveShapeUp() {
        Shape rectangle1 = new Rectangle(new Point(0, 0), 10, 10);
        Shape rectangle2 = new Rectangle(new Point(20, 20), 10, 10);

        model.addShape(rectangle1);
        model.addShape(rectangle2);
        rectangle2.setSelected(true);

        controller.shiftUp();

        assertEquals(rectangle2, model.getShape(0));
    }

    @Test
    void shiftDownShouldMoveShapeDown() {
        Shape rectangle1 = new Rectangle(new Point(0, 0), 10, 10);
        Shape rectangle2 = new Rectangle(new Point(20, 20), 10, 10);

        model.addShape(rectangle1);
        model.addShape(rectangle2);
        rectangle1.setSelected(true);

        controller.shiftDown();

        assertEquals(rectangle1, model.getShape(1));
    }

    @Test
    void shiftTopShouldMoveShapeToTop() {
        Shape rectangle1 = new Rectangle(new Point(0, 0), 10, 10);
        Shape rectangle2 = new Rectangle(new Point(20, 20), 10, 10);
        Shape rectangle3 = new Rectangle(new Point(40, 40), 10, 10);

        model.addShape(rectangle1);
        model.addShape(rectangle2);
        model.addShape(rectangle3);

        rectangle2.setSelected(true);
        controller.shiftTop();

        assertEquals(rectangle2, model.getShape(0));
    }

    @Test
    void shiftBottomShouldMoveShapeToBottom() {
        Shape rectangle1 = new Rectangle(new Point(0, 0), 10, 10);
        Shape rectangle2 = new Rectangle(new Point(20, 20), 10, 10);

        model.addShape(rectangle1);
        model.addShape(rectangle2);
        rectangle1.setSelected(true);

        controller.shiftBottom();

        assertEquals(rectangle1, model.getShape(1));
    }

    @Test
    void shiftUpShouldDoNothingWhenNothingSelected() {
        model.addShape(new Rectangle(new Point(0,0),10,10));
        controller.shiftUp();
        assertEquals(1, model.getShapes().size());
    }
    
    @Test
    void shiftTopShouldDoNothingIfAlreadyAtTop() {
        Shape rectangle1 = new Rectangle(new Point(0,0),10,10);
        Shape rectangle2 = new Rectangle(new Point(10,10),10,10);

        model.addShape(rectangle1);
        model.addShape(rectangle2);

        rectangle1.setSelected(true);
        controller.shiftTop();

        assertEquals(rectangle1, model.getShape(0));
    }
    
    @Test
    void nextCommandShouldParseEditLine() {
        Line original = new Line(
            new Point(0, 0),
            new Point(10, 10),
            false,
            Color.BLACK
        );
        original.setSelected(true);
        model.addShape(original);

        controller.getFileContent().add(
            "1. Edit Line - 0,0,10,10,0 - 20,20,30,30,0"
        );

        controller.nextCommand();

        Line edited = (Line) model.getShape(0);
        assertEquals(20, edited.getStartPoint().getX());
        assertEquals(30, edited.getEndPoint().getX());
    }
    
    @Test
    void nextCommandShouldParseEditRectangle() {
        Rectangle rectangle = new Rectangle(
            new Point(0, 0), 10, 10, false, Color.BLACK, Color.WHITE
        );
        rectangle.setSelected(true);
        model.addShape(rectangle);

        controller.getFileContent().add(
            "1. Edit Rectangle - 0,0,10,10,0,0 - 20,20,30,30,0,0"
        );

        controller.nextCommand();

        Rectangle edited = (Rectangle) model.getShape(0);
        assertEquals(20, edited.getUpperLeftPoint().getX());
        assertEquals(30, edited.getWidth());
    }
    
    @Test
    void nextCommandShouldParseEditCircle() {
        Circle circle = new Circle(new Point(10, 10), 10, false, Color.BLACK, Color.WHITE);
        circle.setSelected(true);
        model.addShape(circle);

        controller.getFileContent().add(
            "1. Edit Circle - 10,10,10,0,0 - 20,20,15,0,0"
        );

        controller.nextCommand();

        Circle edited = (Circle) model.getShape(0);
        assertEquals(20, edited.getCenter().getX());
        assertEquals(15, edited.getRadius());
    }
    
    @Test
    void nextCommandShouldParseEditDonut() {
        Donut donut = new Donut(new Point(10, 10), 20, 10, false, Color.BLACK, Color.WHITE);
        donut.setSelected(true);
        model.addShape(donut);

        controller.getFileContent().add(
            "1. Edit Donut - 10,10,20,10,0,0 - 30,30,25,15,0,0"
        );

        controller.nextCommand();

        Donut edited = (Donut) model.getShape(0);
        assertEquals(30, edited.getCenter().getX());
        assertEquals(15, edited.getInnerRadius());
    }

    @Test
    void nextCommandShouldParseEditHexagon() {
        HexagonAdapter hexagon = new HexagonAdapter();
        hexagon.setX(10);
        hexagon.setY(10);
        hexagon.setR(10);
        hexagon.setSelected(true);
        model.addShape(hexagon);

        controller.getFileContent().add(
            "1. Edit Hexagon - 10,10,10,0,0 - 20,20,15,0,0"
        );

        controller.nextCommand();

        HexagonAdapter edited = (HexagonAdapter) model.getShape(0);
        assertEquals(20, edited.getX());
        assertEquals(15, edited.getR());
    }
    
    @Test
    void nextCommandEditShouldDoNothingWithoutSelectedShape() {
        controller.getFileContent().add(
            "1. Edit Point - 10,10,0 - 20,20,0"
        );

        assertDoesNotThrow(() -> controller.nextCommand());
        assertTrue(model.getShapes().isEmpty());
    }

    @Test
    void deleteShouldRemoveSelectedShape() {
        Shape rectangle = new Rectangle(new Point(0, 0), 10, 10);
        model.addShape(rectangle);
        rectangle.setSelected(true);

        controller.delete();

        assertTrue(model.getShapes().isEmpty());
    }

    @Test
    void undoShouldRemoveLastCommand() {
        Shape rectangle = new Rectangle(new Point(0, 0), 10, 10);
        controller.executeRegularCommand(new DrawCommand(rectangle, model));

        controller.undo();

        assertEquals(0, model.getShapes().size());
    }

    @Test
    void redoShouldRestoreUndo() {
        Shape rectangle = new Rectangle(new Point(0, 0), 10, 10);
        controller.executeRegularCommand(new DrawCommand(rectangle, model));

        controller.undo();
        controller.redo();

        assertEquals(1, model.getShapes().size());
    }
    
    @Test
    void undoAfterShiftShouldRestoreOrder() {
        Shape rectangle1 = new Rectangle(new Point(0,0),10,10);
        Shape rectangle2 = new Rectangle(new Point(10,10),10,10);

        model.addShape(rectangle1);
        model.addShape(rectangle2);

        rectangle2.setSelected(true);
        controller.shiftUp();

        controller.undo();

        assertEquals(rectangle1, model.getShape(0));
        assertEquals(rectangle2, model.getShape(1));
    }
    
    @Test
    void nextCommandShiftThenUndo() {
        Shape rectangle1 = new Rectangle(new Point(0,0),10,10);
        Shape rectangle2 = new Rectangle(new Point(10,10),10,10);

        model.addShape(rectangle1);
        model.addShape(rectangle2);

        controller.getFileContent().add("1. Shift up from 1");
        controller.nextCommand();

        assertEquals(rectangle2, model.getShape(0));

        controller.undo();
        assertEquals(rectangle1, model.getShape(0));
    }


    @Test
    void undoRedoMultipleCommands() {
        Shape rectangle1 = new Rectangle(new Point(0, 0), 10, 10);
        Shape rectangle2 = new Rectangle(new Point(20, 20), 10, 10);

        controller.executeRegularCommand(new DrawCommand(rectangle1, model));
        controller.executeRegularCommand(new DrawCommand(rectangle2, model));

        controller.undo();
        controller.undo();
        assertEquals(0, model.getShapes().size());

        controller.redo();
        controller.redo();
        assertEquals(2, model.getShapes().size());
    }

    @Test
    void notifyObserverShouldNotify() {
        controller.notifyObserver();
        assertTrue(observer.notified);
    }

    private static class TestObserver implements Observer {
        boolean notified = false;

        @Override
        public void update(java.util.ArrayList<Boolean> changes) {
            notified = true;
        }
    }

    private static class TestFrame extends MvcFrame {
        DefaultListModel<String> log = new DefaultListModel<>();

        JToggleButton pointSelected = new JToggleButton();
        JToggleButton lineSelected = new JToggleButton();
        JToggleButton rectangleSelected = new JToggleButton();
        JToggleButton circleSelected = new JToggleButton();
        JToggleButton donutSelected = new JToggleButton();
        JToggleButton hexSelected = new JToggleButton();
        JToggleButton selectSelected = new JToggleButton();

        MvcView view = new MvcView();

        @Override public DefaultListModel<String> getLogContainer() { return log; }
        @Override public MvcView getView() { return view; }

        @Override public JToggleButton getTglbtnPoint() { return pointSelected; }
        @Override public JToggleButton getTglbtnLine() { return lineSelected; }
        @Override public JToggleButton getTglbtnRectangle() { return rectangleSelected; }
        @Override public JToggleButton getTglbtnCircle() { return circleSelected; }
        @Override public JToggleButton getTglbtnDonut() { return donutSelected; }
        @Override public JToggleButton getTglbtnHex() { return hexSelected; }
        @Override public JToggleButton getTglbtnSelect() { return selectSelected; }
    }
}

