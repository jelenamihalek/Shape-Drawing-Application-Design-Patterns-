package geometry;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.Color;

public class Donut extends Circle{
	
	private int innerRadius;
	
	public Donut() {}
	
	public Donut(Point center,int radius,int innerRadius) {
		super(center,radius);
		this.innerRadius=innerRadius;
	}
	
	public Donut(Point center,int radius,int innerRadius,boolean selected) {
		this(center,radius,innerRadius);
		setSelected(selected);
	}
	
	public Donut(Point center, int radius, int innerRadius, boolean selected, Color color) {
		this(center, radius, innerRadius, selected);
		setColor(color);
	}

	public Donut(Point center, int radius, int innerRadius, boolean selected, Color color, Color innerColor) {
		this(center, radius, innerRadius, selected, color);
		setInnerColor(innerColor);
	}

	public double area() {
		return super.area() - innerRadius*innerRadius*Math.PI;
	}
	
	public boolean equals(Object obj) {
		if (!(obj instanceof Donut)) {
            return false;
        }
        Donut other = (Donut) obj;
        return getCenter().equals(other.getCenter())
                && getRadius() == other.getRadius()
                && innerRadius == other.innerRadius;
	}
	
	public boolean contains(int x,int y) {
		double distance=getCenter().distance(x, y);
		return super.contains(x,y) && distance > innerRadius;
	}
	
	public boolean contains(Point p) {
		double distance=getCenter().distance(p.getX(),p.getY());
		return super.contains(p.getX(),p.getY()) && distance > innerRadius;
	}
	
	public void draw(Graphics g) {
		Graphics2D g2d = (Graphics2D)g.create();
        
        Area inner = new Area(getInnerCircle());
        Area outter = new Area(getOutterCircle());
        outter.subtract(inner);

        g2d.setColor(getInnerColor());
        g2d.fill(outter);
        g2d.setColor(getColor());
        g2d.draw(outter);

        if (isSelected()) {
            g2d.setColor(Color.BLUE);
            g2d.drawRect(getCenter().getX() - 3, getCenter().getY() - 3, 6, 6);
            g2d.drawRect(getCenter().getX() + getRadius() - 3, getCenter().getY() - 3, 6, 6);
            g2d.drawRect(getCenter().getX() - getRadius() - 3, getCenter().getY() - 3, 6, 6);
            g2d.drawRect(getCenter().getX() - 3, getCenter().getY() + getRadius() - 3, 6, 6);
            g2d.drawRect(getCenter().getX() - 3, getCenter().getY() - getRadius() - 3, 6, 6);
        }
	}
	
	public Ellipse2D getOutterCircle() {
		return new Ellipse2D.Double(
				getCenter().getX() - getRadius(),
                getCenter().getY() - getRadius(),
                getRadius() * 2,
                getRadius() * 2
        );		
	}
	
	public Ellipse2D getInnerCircle() {
		return new Ellipse2D.Double(
				getCenter().getX() - innerRadius, 
				getCenter().getY() - innerRadius, 
				innerRadius * 2, 
				innerRadius * 2
		);
	}
	
	public int compareTo(Object o) {
		if(o instanceof Donut) {
			return (int)(this.area()-((Donut)o).area());
		}
		return 0;
	}
	
	public int getInnerRadius() {
		return innerRadius;
	}

	public void setInnerRadius(int innerRadius) {
		this.innerRadius = innerRadius;
	}

	public String toString() {
		return String.format(
				"%d,%d,%d,%d,%d,%d", 
				center.getX(), 
				center.getY(),getRadius(),
				innerRadius, 
				getColor().getRGB(),
				getInnerColor().getRGB());
	}
	
	public Shape cloneIt() {
		return new Donut(
                new Point(getCenter().getX(), getCenter().getY()),
                getRadius(),
                innerRadius,
                isSelected(),
                getColor(),
                getInnerColor()
        );
    }
}
