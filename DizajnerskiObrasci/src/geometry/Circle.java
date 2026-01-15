package geometry;

import java.awt.Color;
import java.awt.Graphics;

public class Circle extends SurfaceShape{
		
	protected Point center;
	private int radius;
	
	
	public Circle() {}
	
	public Circle(Point center,int radius) {
		this.center=center;
		this.radius=radius;
	}
	
	public Circle(Point center,int radius,boolean selected) {
		this(center,radius);
		setSelected(selected);
	}
	
	public Circle(Point center, int radius, boolean selected, Color color) {
		this(center, radius, selected);
		this.setColor(color);
	}
	
	public Circle(Point center, int radius, boolean selected, Color color, Color innerColor) {
		this(center, radius, selected, color);
		this.setInnerColor(innerColor);
	}
	
	public double area() {
		return radius*radius*Math.PI;
	}
	
	public double circumference(){
		return 2*radius*Math.PI;	
	}
	
	public boolean equals(Object obj) {
		if(!(obj instanceof Circle)) {
			return false;
		}
		Circle other =(Circle) obj;
		return center.equals(other.center) && radius==other.radius;
	}
	
	public boolean contains(int x,int y) {
		return center.distance(x, y)<=radius;
	}
	
	public boolean contains(Point p) {
		return center.distance(p.getX(), p.getY())<=radius;
	}
	
	public void fill(Graphics g) {
		g.setColor(getInnerColor());
		g.fillOval(
				this.center.getX() - this.radius + 1, 
				this.center.getY() - this.radius + 1,
				this.radius*2 - 2, 
				this.radius*2 - 2
		);	
	}
	
	@Override
	public void draw(Graphics g) {
		g.setColor(getColor());
		g.drawOval(
				this.center.getX() - this.radius, 
				this.center.getY() - this.radius, 
				this.radius*2, this.radius*2
		);
		
		this.fill(g);
		
		if (isSelected()) {
			g.setColor(Color.BLUE);
			g.drawRect(this.center.getX()-3, this.center.getY()-3, 6, 6);
			g.drawRect(this.center.getX()-this.radius-3, this.center.getY()-3, 6, 6);
			g.drawRect(this.center.getX()+this.radius-3, this.center.getY()-3, 6, 6);
			g.drawRect(this.center.getX()-3, this.center.getY()-this.radius-3, 6, 6);
			g.drawRect(this.center.getX()-3, this.center.getY()+this.radius-3, 6, 6);
		}	
	}
	
	@Override
	public void moveTo(int x, int y) {
		center.moveTo(x, y);	
	}
	
	@Override
	public void moveBy(int x, int y) {
		center.moveBy(x, y);	
	}
	
	@Override
	public int compareTo(Object o) {
		if(o instanceof Circle) {
			return (int)(this.area()-((Circle)o).area());
		}
		return 0;
	}
	
	public Point getCenter() {
		return this.center;
	}
	
	public void setCenter(Point center) {
		this.center = center;
	}
	
	public int getRadius() {
		return radius;
	}
	
	public void setRadius(int radius) throws Exception {
		if(radius<0) {
			throw new Exception("Vrednost radiusa ne sme biti negativna");
		}
		this.radius = radius;	
	}

	public String toString() {
		return String.format(
				"%d,%d,%d,%d,%d", 
				center.getX(), 
				center.getY(),
				radius, 
				getColor().getRGB(),
				getInnerColor().getRGB());
	}
	
	public Shape cloneIt() {
		Circle copy = new Circle();
		Point centerCopy = new Point(center.getX(), center.getY());
		
		copy.setCenter(centerCopy);
		
		try {
			copy.setRadius(radius);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		copy.setColor(getColor());
		copy.setInnerColor(getInnerColor());
		
		return copy;
	}
}
