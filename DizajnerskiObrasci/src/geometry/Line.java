package geometry;


import java.awt.Graphics;

import java.awt.Color;



public class Line extends Shape {
	
	private Point startPoint;
	private Point endPoint;
	
	
	public Line() {
		
	}
	public Line(Point startPoint,Point endPoint) {
		this.startPoint=startPoint;
		this.endPoint=endPoint;
	}
	public Line(Point startPoint,Point endPoint,boolean selected ) {
		this(startPoint,endPoint);
				//menja se nakon shape
				setSelected(selected);
	}
	
	public Line(Point startPoint, Point endPoint, boolean selected, Color color) {
		this(startPoint, endPoint, selected);
		this.setColor(color);
	}
	
	
	public double length() {
		
		return this.startPoint.distance(this.endPoint.getX(),this.endPoint.getY());
		
	}
	
	public boolean equals(Object obj) {
		if(obj instanceof Line) {
			Line pomocna=(Line) obj;
			if(this.startPoint.equals(pomocna.startPoint) && this.endPoint.equals(pomocna.endPoint))
				return true;
			else
				return false;
			
		}
		else
			return false;
	}
	
	
	 public boolean contains(int x,int y) {
		 return (this.startPoint.distance(x,y)+this.endPoint.distance(x, y))-this.length()<=2;
		 
		 }
	
	
	 @Override
		public void draw(Graphics g) {
			g.setColor(getColor());
			g.drawLine(this.startPoint.getX(), this.startPoint.getY(), this.endPoint.getX(), this.endPoint.getY());
			
			if(isSelected()) {
				g.setColor(Color.BLUE);
				g.drawRect(this.startPoint.getX()-3, this.startPoint.getY()-3, 6, 6);
				g.drawRect(this.endPoint.getX()-3, this.endPoint.getY()-3, 6, 6);
				g.drawRect(this.middleOfLine().getX()-3, this.middleOfLine().getY()-3, 6, 6);
			}
			
	 	}
	
	@Override
	public void moveTo(int x, int y) {
		
		//necemo je implementirati
	}
	
	public Point middleOfLine() {
		int middleByX = (this.startPoint.getX() + this.endPoint.getX()) / 2;
		int middleByY = (this.startPoint.getY() + this.endPoint.getY()) / 2;
		Point middlePoint = new Point(middleByX, middleByY);
		return middlePoint;
	}
	
	@Override
	public void moveBy(int x, int y) {
		startPoint.moveBy(x, y);
		endPoint.moveBy(x, y);
	}
	
	@Override
	public int compareTo(Object o) {
		if(o instanceof Line) {
			
			return (int)(this.length()-((Line)o).length());
		}
		return 0;
	}
	public void setStartPoint(Point startPoint) {
		this.startPoint = startPoint;
	}
	public Point getStartPoint() {
		return this.startPoint;
	}
	public Point getEndPoint() {
		return this.endPoint;
	}
	public void setEndPoint(Point endPoint) {
		this.endPoint = endPoint;
	}
	
	public String toString() {
		return String.format("%d,%d,%d,%d,%d", startPoint.getX(), startPoint.getY(),endPoint.getX(), endPoint.getY(), getColor().getRGB());
	}

	public Shape cloneIt() {
		Line line = new Line();
		Point p1 = new Point();
		p1.setX(startPoint.getX());
		p1.setY(startPoint.getY());
		Point p2 = new Point();
		p2.setX(endPoint.getX());
		p2.setY(endPoint.getY());
		
		line.setStartPoint(p1);
		line.setEndPoint(p2);
		line.setColor(getColor());
		
		return line;
	}
	
}