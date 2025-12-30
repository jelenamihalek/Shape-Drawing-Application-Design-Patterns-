package patterns.command.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import geometry.Shape;
import mvc.MvcModel;
import patterns.command.contract.Command;

public class DeleteCommand implements Command {

	private List<Shape> inputShapes;
	private MvcModel model;
	private List<Shape> deletedShapes;
	private List<Integer> savedPositions;
	
	public DeleteCommand(List<Shape> shapes, MvcModel model) {
		this.inputShapes = shapes;
		this.model=model;
		savedPositions = new ArrayList<Integer>();
		deletedShapes = new ArrayList<Shape>();
	}
	
	@Override
	public void execute() {
		Iterator<Shape> it = inputShapes.iterator();
		while(it.hasNext()) {
			Shape shape=it.next();
			if (shape.isSelected()) {
				int index = model.getIndex(shape);
				savedPositions.add(index);
				deletedShapes.add(shape);
			}
		}
		
		it = deletedShapes.iterator();
		while(it.hasNext()) {
			Shape shape=it.next();
			model.removeShape(shape);
		}
	}

	@Override
	public void unexecute() {
		Iterator<Shape> it =deletedShapes.iterator();
		int i = 0;
		while(it.hasNext()) {
			Shape shape=it.next();
			int index = savedPositions.get(i);
			System.out.println(index);
			model.addShape(shape, index);
			i++;
		}
	}

}
