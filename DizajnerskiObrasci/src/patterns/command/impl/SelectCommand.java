package patterns.command.impl;

import geometry.Shape;
import mvc.MvcModel;
import patterns.command.contract.Command;

public class SelectCommand implements Command {

	private Shape shape;
	private MvcModel model;
	
	public SelectCommand(Shape shape, MvcModel model) {
		this.shape=shape;
		this.model=model;
	}
	
	@Override
	public void execute() {
		model.setSelected(shape);
	}

	@Override
	public void unexecute() {
		model.setUnselected(shape);
	}

}
