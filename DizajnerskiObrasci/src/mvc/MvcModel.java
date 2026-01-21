package mvc;

import java.util.ArrayList;
import java.util.List;

import geometry.Point;
import geometry.Shape;

public class MvcModel {

	private List<Shape> shapes = new ArrayList<Shape>();
	private int index;
	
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
	
	public boolean isEmpty() {
		return shapes.isEmpty();
	}
	
	public List<Shape> getShapes() {
		return shapes;
	}
	
	public void removeSelected() {
		shapes.removeIf(shape -> shape.isSelected());
	}
	
	public void deselectAll() {
		shapes.forEach(shape -> shape.setSelected(false));
	}
	
	public void deselectShape(Shape shape) {
		shape.setSelected(false);
	}
	
	public void selectShape(Shape shape) {
		shape.setSelected(true);
	}
	
	public void select(Point point) {
		deselectAll();
		
		for ( index = shapes.size()-1; index >= 0; index--) {
			Shape shape=shapes.get(index);
			
			if(shape.contains(point.getX(), point.getY())) {
				shape.setSelected(true);
				break;
			}
		}
	}
	
	public int getSelectedIndex() {
		for (index = shapes.size()-1; index >= 0; index--) {
			if (shapes.get(index).isSelected()) {
				return index;
			}
		}
		return -1;
	}
	
	public void setSelectedIndex(int newIndex) {
	    if (newIndex < 0 || newIndex >= shapes.size()) return;

	    deselectAll();
	    shapes.get(newIndex).setSelected(true);
	}

	public Shape getSelectedShape() {
		for (index = shapes.size()-1; index >= 0; index--) {
			Shape shape=shapes.get(index);
			
			if (shape.isSelected()) {
				return shape;
			}
		}
		return null;
	}
	
	public void swapPositions(int firstIndex, int secondIndex) {
		Shape temp = shapes.get(firstIndex);
        shapes.set(firstIndex, shapes.get(secondIndex));
        shapes.set(secondIndex, temp); 
	}
	
	public void moveShape(int fromIndex, int toIndex) {
		Shape shape = shapes.remove(fromIndex);
         shapes.add(toIndex, shape);
	}

	public int getSelectedCount() {
		int counter = 0;
		
		for(Shape shape : shapes) {
			if(shape.isSelected()) {
				counter++;
			}
		}
		return counter;	
	}

	public int getIndex(Shape shape) {
		return shapes.indexOf(shape);
	}	
}
