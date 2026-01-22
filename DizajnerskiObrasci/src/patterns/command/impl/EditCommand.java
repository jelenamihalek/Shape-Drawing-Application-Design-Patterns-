package patterns.command.impl;

import geometry.*;
import patterns.adapter.HexagonAdapter;
import patterns.command.contract.Command;

public class EditCommand implements Command {

    private final Shape target;
    private final Shape newState;
    private final Shape oldState;

    public EditCommand(Shape target, Shape newState) {
        if (target == null || newState == null) {
            throw new IllegalArgumentException("Shapes must not be null");
        }

        this.target = target;
        this.newState = newState;
        this.oldState = target.cloneIt();
    }

    @Override
    public void execute() {
        applyState(target, newState);
    }

    @Override
    public void unexecute() {
        applyState(target, oldState);
    }

    private void applyState(Shape target, Shape source) {
        if (target instanceof Point) {
            copyPoint((Point) target, (Point) source);
        } else if (target instanceof Line) {
            copyLine((Line) target, (Line) source);
        } else if (target instanceof Rectangle) {
            copyRectangle((Rectangle) target, (Rectangle) source);
        } else if (target instanceof Donut) {
            copyDonut((Donut) target, (Donut) source);
        } else if (target instanceof Circle) {
            copyCircle((Circle) target, (Circle) source);
        } else if (target instanceof HexagonAdapter) {
            copyHexagon((HexagonAdapter) target, (HexagonAdapter) source);
        }
    }

    private void copyPoint(Point target, Point source) {
        target.setX(source.getX());
        target.setY(source.getY());
        target.setColor(source.getColor());
    }

    private void copyLine(Line target, Line source) {
        target.getStartPoint().setX(source.getStartPoint().getX());
        target.getStartPoint().setY(source.getStartPoint().getY());
        target.getEndPoint().setX(source.getEndPoint().getX());
        target.getEndPoint().setY(source.getEndPoint().getY());
        target.setColor(source.getColor());
    }

    private void copyRectangle(Rectangle target, Rectangle source) {
        target.getUpperLeftPoint().setX(source.getUpperLeftPoint().getX());
        target.getUpperLeftPoint().setY(source.getUpperLeftPoint().getY());
        target.setWidth(source.getWidth());
        target.setHeight(source.getHeight());
        target.setColor(source.getColor());
        target.setInnerColor(source.getInnerColor());
    }

    private void copyCircle(Circle target, Circle source) {
        target.getCenter().setX(source.getCenter().getX());
        target.getCenter().setY(source.getCenter().getY());
        setRadiusSafe(target, source.getRadius());
        target.setColor(source.getColor());
        target.setInnerColor(source.getInnerColor());
    }

    private void copyDonut(Donut target, Donut source) {
        target.getCenter().setX(source.getCenter().getX());
        target.getCenter().setY(source.getCenter().getY());
        setRadiusSafe(target, source.getRadius());
        target.setInnerRadius(source.getInnerRadius());
        target.setColor(source.getColor());
        target.setInnerColor(source.getInnerColor());
    }

    private void copyHexagon(HexagonAdapter target, HexagonAdapter source) {
        target.setX(source.getX());
        target.setY(source.getY());
        target.setR(source.getR());
        target.setColor(source.getColor());
        target.setInnerColor(source.getInnerColor());
    }

    private void setRadiusSafe(Circle circle, int radius) {
        try {
            circle.setRadius(radius);
        } catch (Exception ignored) {
        }
    }
}
