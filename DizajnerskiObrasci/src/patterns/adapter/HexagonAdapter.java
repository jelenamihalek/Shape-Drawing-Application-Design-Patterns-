package patterns.adapter;

import java.awt.Color;
import java.awt.Graphics;

import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import geometry.SurfaceShape;
import hexagon.Hexagon;

public class HexagonAdapter extends SurfaceShape {

	private Hexagon hex;
	
	public HexagonAdapter() {
		this.hex = new Hexagon(0, 0, 0);
	}

	@Override
	public void moveTo(int x, int y) {
		this.hex.setX(x);
		this.hex.setY(y);
	}

	@Override
	public void moveBy(int x, int y) {
		this.hex.setX(this.hex.getX() + x);
		this.hex.setY(this.hex.getY() + y);
	}

	@Override
	public int compareTo(Object o) {
		return 0;
	}

	@Override
	public boolean contains(Point p) {
		boolean doesContain = this.hex.doesContain(p.getX(), p.getY());
		return doesContain;
	}

	@Override
	public void fill(Graphics g) {
	}

	@Override
	public boolean contains(int x, int y) {
		boolean doesContain = this.hex.doesContain(x, y);
		return doesContain;
	}

	@Override
	public void draw(Graphics g) {
		this.hex.paint(g);
	}
	
	@Override
	public boolean isSelected() {
		return this.hex.isSelected();
	}
	
	@Override
	public void setSelected(boolean selected) {
		this.hex.setSelected(selected);
	}
	
	public int getX() {
		return this.hex.getX();
	}
	
	public int getY() {
		return this.hex.getY();
	}
	
	public int getR() {
		return this.hex.getR();
	}
	
	@Override
	public void setColor(Color color) {
		this.hex.setBorderColor(color);
	}
	
	@Override
	public void setInnerColor(Color innerColor) {
		this.hex.setAreaColor(innerColor);
	}
	
	@Override
	public Color getColor() {
		return this.hex.getBorderColor();
	}
	
	@Override
	public Color getInnerColor() {
		return this.hex.getAreaColor();
	}
	
	public void setR(int r) {
		this.hex.setR(r);
	}
	public void setX(int x) {
		this.hex.setX(x);
	}
	
	public void setY(int y) {
		this.hex.setY(y);
	}
	
	public String toString() {
		return String.format(
				"%d,%d,%d,%d,%d",
				getX(),
				getY(),
				getR(), 
				getColor().getRGB(),
				getInnerColor().getRGB());
	}
	
	public Shape cloneIt() {
		HexagonAdapter hex = new HexagonAdapter();
		
		hex.setX(getX());
		hex.setY(getY());
		hex.setR(getR());
		hex.setColor(getColor());
		hex.setInnerColor(getInnerColor());
		
		return hex;
	}
}
