package patterns.command.impl;

import geometry.Circle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import patterns.adapter.HexagonAdapter;
import patterns.command.contract.Command;

public class EditCommand implements Command {

	private Shape shapeOnStart;
	private Shape updateShape;
	private Shape shapeOnStartClone;
	
	public EditCommand(Shape shapeOnStart, Shape updateShape) {
		this.shapeOnStart=shapeOnStart;
		this.updateShape=updateShape;
		this.shapeOnStartClone=shapeOnStart.cloneIt();
	}
	
	@Override
	public void execute() {
		if (shapeOnStart instanceof Point) {
			Point p=(Point)shapeOnStart;
			Point pUpdate=(Point)updateShape;
			p.setX(pUpdate.getX());
			p.setY(pUpdate.getY());
			p.setColor(pUpdate.getColor());
		} else if (shapeOnStart instanceof Line) {
			Line l=(Line)shapeOnStart;
			Line lUpdate=(Line)updateShape;
			l.getStartPoint().setX(lUpdate.getStartPoint().getX());
			l.getStartPoint().setY(lUpdate.getStartPoint().getY());
			l.getEndPoint().setX(lUpdate.getEndPoint().getX());
			l.getEndPoint().setY(lUpdate.getEndPoint().getY());
			l.setColor(lUpdate.getColor());
		} else if (shapeOnStart instanceof Rectangle) {
			Rectangle r=(Rectangle)shapeOnStart;
			Rectangle rUpdate=(Rectangle)updateShape;
			r.getUpperLeftPoint().setX(rUpdate.getUpperLeftPoint().getX());
			r.getUpperLeftPoint().setY(rUpdate.getUpperLeftPoint().getY());
			r.setHeight(rUpdate.getHeight());
			r.setWidth(rUpdate.getWidth());
			r.setColor(rUpdate.getColor());
			r.setInnerColor(rUpdate.getInnerColor());
		} else if (shapeOnStart instanceof Donut) {
			Donut d=(Donut)shapeOnStart;
			Donut dUpdate=(Donut)updateShape;
			d.getCenter().setX(dUpdate.getCenter().getX());
			d.getCenter().setY(dUpdate.getCenter().getY());
			try { d.setRadius(dUpdate.getRadius());} catch (Exception e) {}
			d.setInnerRadius(dUpdate.getInnerRadius());
			d.setColor(dUpdate.getColor());
			d.setInnerColor(dUpdate.getInnerColor());
		} else if (shapeOnStart instanceof Circle) {
			Circle c=(Circle)shapeOnStart;
			Circle cUpdate=(Circle)updateShape;
			c.getCenter().setX(cUpdate.getCenter().getX());
			c.getCenter().setY(cUpdate.getCenter().getY());
			try { c.setRadius(cUpdate.getRadius());} catch (Exception e) {}
			c.setColor(cUpdate.getColor());
			c.setInnerColor(cUpdate.getInnerColor());
		} else if (shapeOnStart instanceof HexagonAdapter) {
			HexagonAdapter h=(HexagonAdapter)shapeOnStart;
			HexagonAdapter hUpdate=(HexagonAdapter)updateShape;
			h.setX(hUpdate.getX());
			h.setY(hUpdate.getY());
			h.setR(hUpdate.getR());
			h.setColor(hUpdate.getColor());
			h.setInnerColor(hUpdate.getInnerColor());
		}
		
	}
	@Override
	public void unexecute() {
		if (shapeOnStart instanceof Point) {
			Point p=(Point)shapeOnStart;
			Point pUpdate=(Point)shapeOnStartClone;
			p.setX(pUpdate.getX());
			p.setY(pUpdate.getY());
			p.setColor(pUpdate.getColor());
		} else if (shapeOnStart instanceof Line) {
			Line l=(Line)shapeOnStart;
			Line lUpdate=(Line)shapeOnStartClone;
			l.getStartPoint().setX(lUpdate.getStartPoint().getX());
			l.getStartPoint().setY(lUpdate.getStartPoint().getY());
			l.getEndPoint().setX(lUpdate.getEndPoint().getX());
			l.getEndPoint().setY(lUpdate.getEndPoint().getY());
			l.setColor(lUpdate.getColor());
		} else if (shapeOnStart instanceof Rectangle) {
			Rectangle r=(Rectangle)shapeOnStart;
			Rectangle rUpdate=(Rectangle)shapeOnStartClone;
			r.getUpperLeftPoint().setX(rUpdate.getUpperLeftPoint().getX());
			r.getUpperLeftPoint().setY(rUpdate.getUpperLeftPoint().getY());
			r.setHeight(rUpdate.getHeight());
			r.setWidth(rUpdate.getWidth());
			r.setColor(rUpdate.getColor());
			r.setInnerColor(rUpdate.getInnerColor());
		} else if (shapeOnStart instanceof Donut) {
			Donut d=(Donut)shapeOnStart;
			Donut dUpdate=(Donut)shapeOnStartClone;
			d.getCenter().setX(dUpdate.getCenter().getX());
			d.getCenter().setY(dUpdate.getCenter().getY());
			try { d.setRadius(dUpdate.getRadius());} catch (Exception e) {}
			d.setInnerRadius(dUpdate.getInnerRadius());
			d.setColor(dUpdate.getColor());
			d.setInnerColor(dUpdate.getInnerColor());
		} else if (shapeOnStart instanceof Circle) {
			Circle c=(Circle)shapeOnStart;
			Circle cUpdate=(Circle)shapeOnStartClone;
			c.getCenter().setX(cUpdate.getCenter().getX());
			c.getCenter().setY(cUpdate.getCenter().getY());
			try { c.setRadius(cUpdate.getRadius());} catch (Exception e) {}
			c.setColor(cUpdate.getColor());
			c.setInnerColor(cUpdate.getInnerColor());
		} else if (shapeOnStart instanceof HexagonAdapter) {
			HexagonAdapter h=(HexagonAdapter)shapeOnStart;
			HexagonAdapter hUpdate=(HexagonAdapter)shapeOnStartClone;
			h.setX(hUpdate.getX());
			h.setY(hUpdate.getY());
			h.setR(hUpdate.getR());
			h.setColor(hUpdate.getColor());
			h.setInnerColor(hUpdate.getInnerColor());
		}
	}
	
	
}
