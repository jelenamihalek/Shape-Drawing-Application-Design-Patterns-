package mvc;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;

import geometry.Point;
import geometry.Shape;

public class MvcModel {

	private ArrayList<Shape> shapes = new ArrayList<Shape>();
	private int i;
	
	public void addShape(Shape shape) {
		shapes.add(shape);
	}
	public void addShape(Shape shape, int index) {
		shapes.add(index, shape);
	}
	
	public Shape getShape(int index) {
		return shapes.get(index);
	}
	public void removeShape(Shape shape) {
		shapes.remove(shape);
	}
	
	public void setShape(int index, Shape shape) {
		shapes.set(index, shape);
	}
	
	public void removeSelected() {
		shapes.removeIf(shape -> shape.isSelected());
	}
	
	public void deselect() {
		shapes.forEach(shape -> shape.setSelected(false));
	}
	
	public void select(Point point) {
		for (i = shapes.size()-1; i >= 0; i--) {
			if (shapes.get(i).contains(point.getX(), point.getY())) {
				shapes.get(i).setSelected(true);
				return;
			}
		}
	}
	
	public int getSelected() {
		for (i = shapes.size()-1; i >= 0; i--) {
			if (shapes.get(i).isSelected()) {
				return i;
			}
		}
		return -1;
	}
	
	public Shape getSelectedShape() {
		for (i = shapes.size()-1; i >= 0; i--) {
			if (shapes.get(i).isSelected()) {
				return shapes.get(i);
			}
		}
		return null;
	}
	
	public boolean isEmpty() {
		return shapes.isEmpty();
	}
	
	public ArrayList<Shape> getShapes() {
		return shapes;
	}
	
	public void rotatePositions(int index1, int index2) {
		 Shape temp = shapes.get(index1);
        shapes.set(index1, shapes.get(index2));
        shapes.set(index2, temp); 
	}
	
	public void putOnPositionFrom(int from, int to) {
		Shape temp = shapes.get(from);
	     shapes.remove(from);
         shapes.add(to, temp);
	}

	public void setSelected(Shape shape) {
		shape.setSelected(true);
	}
	
	public void setUnselected(Shape shape) {
		shape.setSelected(false);
	}

	public int getSelectedNumber() {
		int counter = 0;
		Iterator<Shape> it =shapes.iterator();
		while(it.hasNext()) {
			Shape shape=it.next();
			if (shape.isSelected()) {
				counter++;
			}
		}
		
		return counter;	
	}
	

	public int getIndex(Shape shape) {
		return shapes.indexOf(shape);
	}
	
}
