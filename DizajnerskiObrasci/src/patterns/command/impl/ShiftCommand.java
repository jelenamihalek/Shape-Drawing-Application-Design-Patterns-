package patterns.command.impl;

import geometry.Shape;
import mvc.MvcModel;
import patterns.command.contract.Command;

public class ShiftCommand implements Command {

	private int index;
	private int action;
	private MvcModel model;
	
	public ShiftCommand(int index, MvcModel model, int action) {
		this.index=index;
		this.model=model;
		this.action=action;
	}
	
	@Override
	public void execute() {
		if (action == 1) {
			model.rotatePositions(index, index + 1);
		} else 	if (action == 2) {
			model.rotatePositions(index, index -1);
		} else 	if (action == 3) {
			model.putOnPositionFrom(index, model.getShapes().size() - 1);
		} else 	if (action == 4) {
			model.putOnPositionFrom(index, 0);
		}
	}

	@Override
	public void unexecute() {
		if (action == 1) {
			model.rotatePositions(index, index + 1);
		} else 	if (action == 2) {
			model.rotatePositions(index, index -1);
		} else 	if (action == 3) {
			model.putOnPositionFrom(model.getShapes().size() - 1, index);
		} else 	if (action == 4) {
			model.putOnPositionFrom(0, index);
		}
	}

}
