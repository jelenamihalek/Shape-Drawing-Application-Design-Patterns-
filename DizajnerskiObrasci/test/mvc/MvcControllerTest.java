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

    /* =========================
     * BASIC COMMAND EXECUTION
     * ========================= */

    @Test
    void executeRegularCommandShouldAddShape() {
        Shape r = new Rectangle(new Point(10, 10), 20, 20, false, Color.BLACK, Color.RED);

        controller.executeRegularCommand(new DrawCommand(r, model));

        assertEquals(1, model.getShapes().size());
        assertTrue(observer.notified);
    }

    /* =========================
     * DRAWING – POINT
     * ========================= */

    @Test
    void mouseClickedShouldDrawPoint() {
        frame.pointSelected.setSelected(true);

        MouseEvent e = new MouseEvent(
            frame.getView(), 0, 0, 0, 15, 15, 1, false
        );

        controller.mouseClicked(e);

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShape(0) instanceof Point);
    }

    /* =========================
     * DRAWING – LINE (2 clicks)
     * ========================= */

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

    /* =========================
     * DRAWING – RECTANGLE
     * ========================= */

    @Test
    void mouseClickedShouldDrawRectangle() {
        frame.rectangleSelected.setSelected(true);

        MouseEvent e = new MouseEvent(
            frame.getView(), 0, 0, 0, 20, 20, 1, false
        );

        controller.mouseClicked(e);

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShape(0) instanceof Rectangle);
    }

    /* =========================
     * DRAWING – CIRCLE
     * ========================= */

    @Test
    void mouseClickedShouldDrawCircle() {
        frame.circleSelected.setSelected(true);

        MouseEvent e = new MouseEvent(
            frame.getView(), 0, 0, 0, 30, 30, 1, false
        );

        controller.mouseClicked(e);

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShape(0) instanceof Circle);
    }

    /* =========================
     * DRAWING – DONUT
     * ========================= */

    @Test
    void mouseClickedShouldDrawDonut() {
        frame.donutSelected.setSelected(true);

        MouseEvent e = new MouseEvent(
            frame.getView(), 0, 0, 0, 40, 40, 1, false
        );

        controller.mouseClicked(e);

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShape(0) instanceof Donut);
    }

    /* =========================
     * DRAWING – HEXAGON
     * ========================= */

    @Test
    void mouseClickedShouldDrawHexagon() {
        frame.hexSelected.setSelected(true);

        MouseEvent e = new MouseEvent(
            frame.getView(), 0, 0, 0, 60, 60, 1, false
        );

        controller.mouseClicked(e);

        assertEquals(1, model.getShapes().size());
        assertTrue(model.getShape(0) instanceof HexagonAdapter);
    }

    /* =========================
     * SELECTION
     * ========================= */

    @Test
    void mouseClickedShouldSelectShape() {
        Shape r = new Rectangle(new Point(0, 0), 50, 50, false, Color.BLACK, Color.RED);
        model.addShape(r);

        frame.selectSelected.setSelected(true);

        MouseEvent e = new MouseEvent(
            frame.getView(), 0, 0, 0, 10, 10, 1, false
        );

        controller.mouseClicked(e);

        assertTrue(r.isSelected());
    }

    @Test
    void mouseClickedOutsideShapeShouldUnselectAll() {
        Shape r = new Rectangle(new Point(0, 0), 10, 10);
        model.addShape(r);
        r.setSelected(true);

        frame.selectSelected.setSelected(true);

        MouseEvent e = new MouseEvent(
            frame.getView(), 0, 0, 0, 200, 200, 1, false
        );

        controller.mouseClicked(e);

        assertFalse(r.isSelected());
    }


    @Test
    void editShouldDoNothingWhenNothingIsSelected() {
        Shape r = new Rectangle(new Point(0, 0), 10, 10);
        model.addShape(r);

        controller.edit();

        assertEquals(1, model.getShapes().size());
        assertFalse(r.isSelected());
    }

    @Test
    void editPointShouldNotCrashWhenDialogIsCancelled() {
        Point p = new Point(10, 10);
        model.addShape(p);
        p.setSelected(true);

        assertDoesNotThrow(() -> controller.edit());
        assertEquals(1, model.getShapes().size());
    }

    @Test
    void editRectangleShouldNotCrashWhenDialogIsCancelled() {
        Rectangle r = new Rectangle(new Point(0, 0), 10, 10);
        model.addShape(r);
        r.setSelected(true);

        assertDoesNotThrow(() -> controller.edit());
        assertEquals(1, model.getShapes().size());
    }

    @Test
    void editCircleShouldNotCrashWhenDialogIsCancelled() {
        Circle c = new Circle(new Point(0, 0), 10);
        model.addShape(c);
        c.setSelected(true);

        assertDoesNotThrow(() -> controller.edit());
        assertEquals(1, model.getShapes().size());
    }

    @Test
    void editDonutShouldNotCrashWhenDialogIsCancelled() {
        Donut d = new Donut(new Point(0, 0), 20, 10);
        model.addShape(d);
        d.setSelected(true);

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
        Shape r1 = new Rectangle(new Point(0, 0), 10, 10);
        Shape r2 = new Rectangle(new Point(20, 20), 10, 10);

        model.addShape(r1);
        model.addShape(r2);

        controller.getFileContent().add("1. Shift up from 1");

        controller.nextCommand();

        assertEquals(r2, model.getShape(0));
    }
    @Test
    void nextCommandShouldHandleUndo() {
        Shape r = new Rectangle(new Point(0, 0), 10, 10);
        controller.executeRegularCommand(new DrawCommand(r, model));

        controller.getFileContent().add("1. Undo");

        controller.nextCommand();

        assertEquals(0, model.getShapes().size());
    }
    @Test
    void nextCommandShouldHandleRedo() {
        Shape r = new Rectangle(new Point(0, 0), 10, 10);
        controller.executeRegularCommand(new DrawCommand(r, model));
        controller.undo();

        controller.getFileContent().add("1. Redo");

        controller.nextCommand();

        assertEquals(1, model.getShapes().size());
    }
    @Test
    void deleteShouldDoNothingWhenNothingSelected() {
        Shape r = new Rectangle(new Point(0, 0), 10, 10);
        model.addShape(r);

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


    /* =========================
     * SHIFT COMMANDS
     * ========================= */

    @Test
    void shiftUpShouldMoveShapeUp() {
        Shape r1 = new Rectangle(new Point(0, 0), 10, 10);
        Shape r2 = new Rectangle(new Point(20, 20), 10, 10);

        model.addShape(r1);
        model.addShape(r2);
        r2.setSelected(true);

        controller.shiftUp();

        assertEquals(r2, model.getShape(0));
    }

    @Test
    void shiftDownShouldMoveShapeDown() {
        Shape r1 = new Rectangle(new Point(0, 0), 10, 10);
        Shape r2 = new Rectangle(new Point(20, 20), 10, 10);

        model.addShape(r1);
        model.addShape(r2);
        r1.setSelected(true);

        controller.shiftDown();

        assertEquals(r1, model.getShape(1));
    }

    @Test
    void shiftTopShouldMoveShapeToTop() {
        Shape r1 = new Rectangle(new Point(0, 0), 10, 10);
        Shape r2 = new Rectangle(new Point(20, 20), 10, 10);
        Shape r3 = new Rectangle(new Point(40, 40), 10, 10);

        model.addShape(r1);
        model.addShape(r2);
        model.addShape(r3);

        r2.setSelected(true);
        controller.shiftTop();

        assertEquals(r2, model.getShape(0));
    }

    @Test
    void shiftBottomShouldMoveShapeToBottom() {
        Shape r1 = new Rectangle(new Point(0, 0), 10, 10);
        Shape r2 = new Rectangle(new Point(20, 20), 10, 10);

        model.addShape(r1);
        model.addShape(r2);
        r1.setSelected(true);

        controller.shiftBottom();

        assertEquals(r1, model.getShape(1));
    }

    @Test
    void shiftUpShouldDoNothingWhenNothingSelected() {
        model.addShape(new Rectangle(new Point(0,0),10,10));
        controller.shiftUp();
        assertEquals(1, model.getShapes().size());
    }
    
    @Test
    void shiftTopShouldDoNothingIfAlreadyAtTop() {
        Shape r1 = new Rectangle(new Point(0,0),10,10);
        Shape r2 = new Rectangle(new Point(10,10),10,10);

        model.addShape(r1);
        model.addShape(r2);

        r1.setSelected(true);
        controller.shiftTop();

        assertEquals(r1, model.getShape(0));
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
        Rectangle r = new Rectangle(
            new Point(0, 0), 10, 10, false, Color.BLACK, Color.WHITE
        );
        r.setSelected(true);
        model.addShape(r);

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
        Circle c = new Circle(new Point(10, 10), 10, false, Color.BLACK, Color.WHITE);
        c.setSelected(true);
        model.addShape(c);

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
        Donut d = new Donut(new Point(10, 10), 20, 10, false, Color.BLACK, Color.WHITE);
        d.setSelected(true);
        model.addShape(d);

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
        HexagonAdapter h = new HexagonAdapter();
        h.setX(10);
        h.setY(10);
        h.setR(10);
        h.setSelected(true);
        model.addShape(h);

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

    /* =========================
     * DELETE
     * ========================= */

    @Test
    void deleteShouldRemoveSelectedShape() {
        Shape r = new Rectangle(new Point(0, 0), 10, 10);
        model.addShape(r);
        r.setSelected(true);

        controller.delete();

        assertTrue(model.getShapes().isEmpty());
    }

    /* =========================
     * UNDO / REDO
     * ========================= */

    @Test
    void undoShouldRemoveLastCommand() {
        Shape r = new Rectangle(new Point(0, 0), 10, 10);
        controller.executeRegularCommand(new DrawCommand(r, model));

        controller.undo();

        assertEquals(0, model.getShapes().size());
    }

    @Test
    void redoShouldRestoreUndo() {
        Shape r = new Rectangle(new Point(0, 0), 10, 10);
        controller.executeRegularCommand(new DrawCommand(r, model));

        controller.undo();
        controller.redo();

        assertEquals(1, model.getShapes().size());
    }
    
    @Test
    void undoAfterShiftShouldRestoreOrder() {
        Shape r1 = new Rectangle(new Point(0,0),10,10);
        Shape r2 = new Rectangle(new Point(10,10),10,10);

        model.addShape(r1);
        model.addShape(r2);

        r2.setSelected(true);
        controller.shiftUp();

        controller.undo();

        assertEquals(r1, model.getShape(0));
        assertEquals(r2, model.getShape(1));
    }
    
    @Test
    void nextCommandShiftThenUndo() {
        Shape r1 = new Rectangle(new Point(0,0),10,10);
        Shape r2 = new Rectangle(new Point(10,10),10,10);

        model.addShape(r1);
        model.addShape(r2);

        controller.getFileContent().add("1. Shift up from 1");
        controller.nextCommand();

        assertEquals(r2, model.getShape(0));

        controller.undo();
        assertEquals(r1, model.getShape(0));
    }


    @Test
    void undoRedoMultipleCommands() {
        Shape r1 = new Rectangle(new Point(0, 0), 10, 10);
        Shape r2 = new Rectangle(new Point(20, 20), 10, 10);

        controller.executeRegularCommand(new DrawCommand(r1, model));
        controller.executeRegularCommand(new DrawCommand(r2, model));

        controller.undo();
        controller.undo();
        assertEquals(0, model.getShapes().size());

        controller.redo();
        controller.redo();
        assertEquals(2, model.getShapes().size());
    }

    /* =========================
     * OBSERVER
     * ========================= */

    @Test
    void notifyObserverShouldNotify() {
        controller.notifyObserver();
        assertTrue(observer.notified);
    }

    /* =========================
     * TEST HELPERS
     * ========================= */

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

