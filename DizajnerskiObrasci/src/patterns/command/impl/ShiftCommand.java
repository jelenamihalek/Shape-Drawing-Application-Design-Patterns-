package patterns.command.impl;

import geometry.Shape;
import mvc.MvcModel;
import patterns.command.contract.Command;

public class ShiftCommand implements Command {

	private int action;
	private MvcModel model;
	private int oldIndex;
    private int newIndex;
    private Shape shape;

    
	
	public ShiftCommand(Shape shape, MvcModel model, int action) {
		this.shape=shape;
		this.model=model;
		this.action=action;
	}
	
	@Override
	public void execute() {
		oldIndex = model.getIndex(shape);
	    int size = model.getShapes().size();

	    if (oldIndex == -1) return;

	    	switch (action) {
	          	case 1: 
	                if (oldIndex < size - 1) {
	                    newIndex = oldIndex + 1;
	                } else return;
	                break;

	          	case 2: 
	                if (oldIndex > 0) {
	                    newIndex = oldIndex - 1;
	                } else return;
	                break;

	            case 3: 
	                if (oldIndex < size - 1) {
	                    newIndex = size - 1;
	                } else return;
	                break;

	            case 4: 
	                if (oldIndex > 0) {
	                    newIndex = 0;
	                } else return;
	                break;

	            default:
	                return;
	        }
	    	
	        model.moveShape(oldIndex, newIndex);
	}

	@Override
	public void unexecute() {
		model.moveShape(newIndex, oldIndex);
	}
}
