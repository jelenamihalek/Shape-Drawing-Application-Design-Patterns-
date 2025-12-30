package patterns.command.impl;

import java.util.Iterator;
import java.util.List;

import geometry.Shape;
import mvc.MvcModel;
import patterns.command.contract.Command;

public class UnselectCommand implements Command {

	private List<Shape> shapes;
	private MvcModel model;
	
	public UnselectCommand(List<Shape> shapes, MvcModel model) {
		this.shapes=shapes;
		this.model=model;
	}
	@Override
	public void execute() {
		Iterator<Shape> it =shapes.iterator();
		while(it.hasNext()) {
			Shape shape=it.next();	
			model.setUnselected(shape);
		}
	}

	@Override
	public void unexecute() {
		Iterator<Shape> it =shapes.iterator();
		while(it.hasNext()) {
			Shape shape=it.next();	
			model.setSelected(shape);
		}
	}

}
