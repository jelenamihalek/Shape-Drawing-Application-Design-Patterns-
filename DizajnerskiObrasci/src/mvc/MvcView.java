package mvc;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.JPanel;

import geometry.Shape;

public class MvcView extends JPanel {

private MvcModel model;
	
	public MvcView() {
		setBackground(Color.WHITE);
	}
	
	public void paint(Graphics g) {
		super.paint(g);
		Iterator<Shape> it =model.getShapes().iterator();
		while(it.hasNext())
			it.next().draw(g);
	}
	
	public void setModel(MvcModel model) {
		this.model = model;
	}
}
