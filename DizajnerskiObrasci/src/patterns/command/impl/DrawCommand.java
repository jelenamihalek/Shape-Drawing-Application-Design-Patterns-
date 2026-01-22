package patterns.command.impl;

import java.util.List;

import geometry.Shape;
import mvc.MvcModel;
import patterns.command.contract.Command;

public class DrawCommand implements Command {

	private Shape shape;
	private MvcModel model;
	
	public DrawCommand(Shape shape,MvcModel model) {
		this.shape=shape;
		this.model=model;
	}
	
	@Override
	public void execute() {
		model.addShape(shape);
	}

	@Override
	public void unexecute() {
		model.removeShape(shape);
	}
	
}
