package mvc;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.stream.Stream;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileSystemView;

import drawing.DlgCircle;
import drawing.DlgDonut;
import drawing.DlgHex;
import drawing.DlgLine;
import drawing.DlgPoint;
import drawing.DlgRectangle;
import geometry.Circle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import patterns.adapter.HexagonAdapter;
import patterns.command.contract.Command;
import patterns.command.impl.DeleteCommand;
import patterns.command.impl.DrawCommand;
import patterns.command.impl.EditCommand;
import patterns.command.impl.SelectCommand;
import patterns.command.impl.ShiftCommand;
import patterns.command.impl.UnselectCommand;
import patterns.observer.Observable;
import patterns.observer.Observer;
import patterns.strategy.DataSaver;
import patterns.strategy.implementation.SaveSerializedStrategy;
import patterns.strategy.implementation.SaveTextualStrategy;

public class MvcController implements Observable {
	private MvcModel model;
	private MvcFrame frame;
	private Observer observer;
	
	private boolean lineWaitingForSecondPoint = false;
	private Point lineFirstPoint;
	
	private Stack<Command> undoStack = new Stack<>();
    private Stack<Command> redoStack = new Stack<>();
    
    private ArrayList<String> fileContent = new ArrayList<String>();
    
    private DataSaver dataSaver;
    
    public MvcController() {
    	this.dataSaver = new DataSaver();
    }
    
	public void mouseClicked(MouseEvent e) {
		Point mouseClick = new Point(e.getX(), e.getY());
		
		if (frame.getTglbtnSelect().isSelected()) {
			ArrayList<Shape> selectedShapes = new ArrayList<Shape>();
			boolean shapeMatched = false;
			for (int i = model.getShapes().size() - 1; i >= 0; i--) {
				Shape shape = model.getShapes().get(i);
				
				if (shape.isSelected()) {
					selectedShapes.add(shape);
				}
					
				if(shape.contains(e.getX(), e.getY()))
				{	
					if(!shape.isSelected())
					{
						SelectCommand command=new SelectCommand(shape, model);
						executeRegularCommand(command);
						int nextLogNumber = frame.getLogContainer().getSize() + 1;
						frame.getLogContainer().add(0, nextLogNumber + ". Selected shape " + shape.getClass().getSimpleName() + " on position " + model.getIndex(shape));
					} else {
						ArrayList<Shape> singleShapeList=new ArrayList<Shape>();
						singleShapeList.add(shape);
						UnselectCommand command=new UnselectCommand(singleShapeList, model);
						executeRegularCommand(command);
						int nextLogNumber = frame.getLogContainer().getSize() + 1;
						frame.getLogContainer().add(0, nextLogNumber + ". Unselected shape "  + shape.getClass().getSimpleName() + " on position " + model.getIndex(shape));
					}
					shapeMatched = true;
					break;
				}
			}
			
			if (shapeMatched == false) {
				UnselectCommand command=new UnselectCommand(selectedShapes, model);
				executeRegularCommand(command);
				int nextLogNumber = frame.getLogContainer().getSize() + 1;
				for (Shape selShape : selectedShapes) {
					frame.getLogContainer().add(0, nextLogNumber + ". UnSelected shape " + selShape.getClass().getSimpleName() + " on position " + model.getIndex(selShape));
				}
			}
			
			frame.getView().repaint();
			return;
		}
		
		if (frame.getTglbtnPoint().isSelected()) {
			DlgPoint dlgPoint = new DlgPoint();
			dlgPoint.setPoint(mouseClick);
			dlgPoint.setColors(frame.getEdgeColor());
			dlgPoint.setVisible(true);
			if(dlgPoint.getPoint() != null)  {
				DrawCommand command = new DrawCommand(dlgPoint.getPoint(), model);
				executeRegularCommand(command);
				int nextLogNumber = frame.getLogContainer().getSize() + 1;
				frame.getLogContainer().add(0, nextLogNumber + ". Draw point - " + dlgPoint.getPoint().toString());
			}
		} else if (frame.getTglbtnLine().isSelected()) {
			if (lineWaitingForSecondPoint) {
				Line line = new Line(lineFirstPoint, mouseClick,false, frame.getEdgeColor());
				DrawCommand command = new DrawCommand(line, model);
				executeRegularCommand(command);
				lineWaitingForSecondPoint = false;
				frame.getView().repaint();
				int nextLogNumber = frame.getLogContainer().getSize() + 1;
				frame.getLogContainer().add(0, nextLogNumber + ". Draw Line - " + line.toString());
			}					
			lineFirstPoint = mouseClick;
			lineWaitingForSecondPoint = true;
		} else if (frame.getTglbtnRectangle().isSelected()) {
			DlgRectangle dlgRectangle = new DlgRectangle();
			dlgRectangle.setPoint(mouseClick);
			dlgRectangle.setColors(frame.getEdgeColor(), frame.getInnerColor());
			dlgRectangle.setVisible(true);
			
			if(dlgRectangle.getRectangle() != null) {
				DrawCommand command = new DrawCommand(dlgRectangle.getRectangle(), model);
				executeRegularCommand(command);
				int nextLogNumber = frame.getLogContainer().getSize() + 1;
				frame.getLogContainer().add(0, nextLogNumber + ". Draw Rectangle - " + dlgRectangle.getRectangle().toString());
			}
		} else if (frame.getTglbtnCircle().isSelected()) {
			DlgCircle dlgCircle = new DlgCircle();
			dlgCircle.setPoint(mouseClick);
			dlgCircle.setColors(frame.getEdgeColor(),frame.getInnerColor());
			dlgCircle.setVisible(true);
			
			if(dlgCircle.getCircle() != null) {
				DrawCommand command = new DrawCommand(dlgCircle.getCircle(), model);
				executeRegularCommand(command);
				int nextLogNumber = frame.getLogContainer().getSize() + 1;
				frame.getLogContainer().add(0, nextLogNumber + ". Draw Circle - " + dlgCircle.getCircle().toString());
			}
		} else if (frame.getTglbtnDonut().isSelected()) {
			DlgDonut dlgDonut = new DlgDonut();
			dlgDonut.setPoint(mouseClick);
			dlgDonut.setColors(frame.getEdgeColor(), frame.getInnerColor());
			dlgDonut.setVisible(true);
			
			if(dlgDonut.getDonut() != null) {
				DrawCommand command = new DrawCommand(dlgDonut.getDonut(), model);
				executeRegularCommand(command);
				int nextLogNumber = frame.getLogContainer().getSize() + 1;
				frame.getLogContainer().add(0, nextLogNumber + ". Draw Donut - " + dlgDonut.getDonut().toString());
			}
		} else if (frame.getTglbtnHex().isSelected()) {
			DlgHex dlgHex = new DlgHex();
			dlgHex.setPoint(mouseClick);
			dlgHex.setColors(frame.getEdgeColor(), frame.getInnerColor());
			dlgHex.setVisible(true);
			
			if(dlgHex.getHexagon() != null) {
				DrawCommand command = new DrawCommand(dlgHex.getHexagon(), model);
				executeRegularCommand(command);
				int nextLogNumber = frame.getLogContainer().getSize() + 1;
				frame.getLogContainer().add(0, nextLogNumber + ". Draw Hexagon - " + dlgHex.getHexagon().toString());
			}
		}
		
		frame.getView().repaint();
	}
	
	
	public void setModel(MvcModel model) {
		this.model = model;
	}
	public void setFrame(MvcFrame frame) {
		this.frame = frame;
	}
	public void edit() {
		int index = model.getSelected();
		if (index == -1) return;
		
		Shape shape = model.getShape(index);
		
		if (shape instanceof Point) {
			Point p = (Point)shape;
			DlgPoint dlgPoint = new DlgPoint();
			dlgPoint.setPoint((Point)shape);
			dlgPoint.setVisible(true);
			
			if(dlgPoint.getPoint() != null) {
				String beforeUpdateLog = p.toString();
				EditCommand command=new EditCommand(p, dlgPoint.getPoint());
				executeRegularCommand(command);
				int nextLogNumber = frame.getLogContainer().getSize() + 1;
				frame.getLogContainer().add(0, nextLogNumber + ". Edit Point - " + beforeUpdateLog + " - " + dlgPoint.getPoint().toString());
			}
		} else if (shape instanceof Line) {
			Line l=(Line)shape;
			DlgLine dlgLine = new DlgLine();
			dlgLine.setLine((Line)shape);
			dlgLine.setVisible(true);
			
			if(dlgLine.getLine() != null) {
				String beforeUpdateLog = l.toString();
				EditCommand command=new EditCommand(l, dlgLine.getLine());
				executeRegularCommand(command);
				int nextLogNumber = frame.getLogContainer().getSize() + 1;
				frame.getLogContainer().add(0, nextLogNumber + ". Edit Line - " + beforeUpdateLog + " - " + dlgLine.getLine().toString());
			}
		} else if (shape instanceof Rectangle) {
			Rectangle r=(Rectangle)shape;
			DlgRectangle dlgRectangle = new DlgRectangle();
			dlgRectangle.setRectangle((Rectangle)shape);
			dlgRectangle.setVisible(true);
			
			if(dlgRectangle.getRectangle() != null) {
				String beforeUpdateLog = r.toString();
				EditCommand command=new EditCommand(r, dlgRectangle.getRectangle());
				executeRegularCommand(command);
				int nextLogNumber = frame.getLogContainer().getSize() + 1;
				frame.getLogContainer().add(0, nextLogNumber + ". Edit Rectangle - " + beforeUpdateLog + " - " + dlgRectangle.getRectangle().toString());
			}
		
		}else if (shape instanceof Donut) {
			Donut c=(Donut)shape;
				DlgDonut dlgDonut = new DlgDonut();
				dlgDonut.setDonut((Donut)shape);
				dlgDonut.setVisible(true);
				
				if(dlgDonut.getDonut() != null) {
					String beforeUpdateLog = c.toString();
					EditCommand command=new EditCommand(c, dlgDonut.getDonut());
					executeRegularCommand(command);
					int nextLogNumber = frame.getLogContainer().getSize() + 1;
					frame.getLogContainer().add(0, nextLogNumber + ". Edit Donut - " + beforeUpdateLog + " - " + dlgDonut.getDonut().toString());
				}
		} else if (shape instanceof Circle) {
			Circle c=(Circle)shape;
			DlgCircle dlgCircle = new DlgCircle();
			dlgCircle.setCircle((Circle)shape);
			dlgCircle.setVisible(true);
			
			if(dlgCircle.getCircle() != null) {
				String beforeUpdateLog = c.toString();
				EditCommand command=new EditCommand(c, dlgCircle.getCircle());
				executeRegularCommand(command);
				int nextLogNumber = frame.getLogContainer().getSize() + 1;
				frame.getLogContainer().add(0, nextLogNumber + ". Edit Circle - " + beforeUpdateLog + " - " + dlgCircle.getCircle().toString());
			}
		}  else if (shape instanceof HexagonAdapter) {
			HexagonAdapter h=(HexagonAdapter)shape;
			DlgHex dlgHexagon = new DlgHex();
			dlgHexagon.setHexagon((HexagonAdapter)shape);
			dlgHexagon.setVisible(true);
			
			if(dlgHexagon.getHexagon() != null) {
				String beforeUpdateLog = h.toString();
				EditCommand command=new EditCommand(h, dlgHexagon.getHexagon());
				executeRegularCommand(command);
				int nextLogNumber = frame.getLogContainer().getSize() + 1;
				frame.getLogContainer().add(0, nextLogNumber + ". Edit Hexagon - " + beforeUpdateLog + " - " + dlgHexagon.getHexagon().toString());
			}
		} 
		
		frame.getView().repaint();
	}


	public void delete() {
		if (model.isEmpty()) return;
		if (JOptionPane.showConfirmDialog(null, "Are you sure you want to proceed with this action?", "Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == 0) {
			List<Shape> shapes = model.getShapes();
			
			int nextLogNumber = frame.getLogContainer().getSize() + 1;
			for (Shape shape : shapes) {
				if (shape.isSelected()) {
					frame.getLogContainer().add(0, nextLogNumber + ". Deleted shape - " + shape.getClass().getSimpleName() + " on position " + model.getIndex(shape));
				}
			}
			
			DeleteCommand command=new DeleteCommand(shapes, model);
			executeRegularCommand(command);
			frame.getView().repaint();
		}
	}


	public void shiftUp() {
		int index = model.getSelected();
		if (index == -1) return;
		
		ShiftCommand command=new ShiftCommand(index, model, 1);
		executeRegularCommand(command);
		
		int nextLogNumber = frame.getLogContainer().getSize() + 1;
		frame.getLogContainer().add(0, nextLogNumber + ". Shift up from " +  String.valueOf(index));
		
		frame.getView().repaint();
	}


	public void shiftDown() {
		int index = model.getSelected();
		if (index == -1) return;
		
		ShiftCommand command=new ShiftCommand(index, model, 2);
		executeRegularCommand(command);
		
		int nextLogNumber = frame.getLogContainer().getSize() + 1;
		frame.getLogContainer().add(0, nextLogNumber + ". Shift down from " +  String.valueOf(index));
		
		frame.getView().repaint();
	}


	public void shiftTop() {
		int index = model.getSelected();
		if (index == -1) return;
		
		ShiftCommand command=new ShiftCommand(index, model, 3);
		executeRegularCommand(command);
		
		int nextLogNumber = frame.getLogContainer().getSize() + 1;
		frame.getLogContainer().add(0, nextLogNumber + ". Shift top from " +  String.valueOf(index));
		
		frame.getView().repaint();
	}


	public void shiftBottom() {
		int index = model.getSelected();
		if (index == -1) return;
		
		ShiftCommand command=new ShiftCommand(index, model, 4);
		executeRegularCommand(command);
		
		int nextLogNumber = frame.getLogContainer().getSize() + 1;
		frame.getLogContainer().add(0, nextLogNumber + ". Shift bottom from " +  String.valueOf(index));
		
		frame.getView().repaint();
	}


	public void saveComplete() {
		if (model.getShapes().size() == 0) {
			JOptionPane.showMessageDialog(null, "No elements are painted");
			return;
		}
		
		JFileChooser chooser = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());

		if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
			 File file= chooser.getSelectedFile();
			 
			 SaveSerializedStrategy strategy = new SaveSerializedStrategy();
			 dataSaver.setStrategy(strategy);
			 
			 boolean success = dataSaver.saveData(model.getShapes(), file.getAbsolutePath() + ".ser");
			 if (success)
				 JOptionPane.showMessageDialog(null, "Save successful");
		}
	}


	public void readComplete() {
		JFileChooser chooser = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());

		if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
			try {
			    FileInputStream fis = new FileInputStream(chooser.getSelectedFile().getAbsolutePath());
			    ObjectInputStream ois = new ObjectInputStream(fis); 
			    ArrayList<Shape> readValue = (ArrayList<Shape>) ois.readObject();
			    
			    model.getShapes().clear();
			    
			    for (Shape s : readValue) {
			    	model.addShape(s);
			    };
			    
			    ois.close();
			    fis.close();
			    frame.getView().repaint();
			    JOptionPane.showMessageDialog(null, "Read successful");
			} catch (Exception e) {
				JOptionPane.showMessageDialog(null, "Read failed");
			}
		}
	}
	
	public void saveText() {
		if (frame.getLogContainer().size() == 0) {
			JOptionPane.showMessageDialog(null, "No logs are present");
			return;
		}
		
		JFileChooser chooser = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());

		if (chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {
			 File file= chooser.getSelectedFile();
			 
			 SaveTextualStrategy strategy = new SaveTextualStrategy();
			 dataSaver.setStrategy(strategy);
			 
			 String fileContent = "";
			 for (int i=frame.getLogContainer().getSize() - 1;i>=0;i--) {
				 fileContent += frame.getLogContainer().get(i) + System.lineSeparator();
			 }
			 
			 boolean success = dataSaver.saveData(fileContent, file.getAbsolutePath() + ".txt");
			 if (success)
				 JOptionPane.showMessageDialog(null, "Save successful");
			 
		}
	}
	
	public void readText() {
		JFileChooser chooser = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());

		if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
			try {

				fileContent.clear();
				
		        try (Stream<String> stream = Files.lines(Paths.get(chooser.getSelectedFile().getAbsolutePath()))) {
		            stream.forEach(x -> {
		            	fileContent.add(x);
		            });
		            stream.close();
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
			    
			    model.getShapes().clear();
			    frame.getLogContainer().clear();
			    undoStack = new Stack<Command>();
			    redoStack = new Stack<Command>();
			    
			    notifyObserver();
			    
			    frame.getView().repaint();
			    JOptionPane.showMessageDialog(null, "Read successful");
			} catch (Exception e) {
				JOptionPane.showMessageDialog(null, "Read failed");
			}
		}
	}
	
	private int toInt(String s) {
		return Integer.parseInt(s);
	}
	

	public void nextCommand() {
		String row = fileContent.get(0);
		Command command = null;;
		if (row.toLowerCase().contains("draw point")) {
			String[] parts=row.split(" ");
			String[] characteristics = parts[4].split(",");
			Point p = new Point(toInt(characteristics[0]), toInt(characteristics[1]), false, new Color(toInt(characteristics[2])));
			command = new DrawCommand(p, model);
		} else if (row.toLowerCase().contains("draw line")) {
			String[] parts=row.split(" ");
			String[] characteristics = parts[4].split(",");
			Line l = new Line(new Point(toInt(characteristics[0]), toInt(characteristics[1])), new Point(toInt(characteristics[2]), toInt(characteristics[3])), false, new Color(toInt(characteristics[4])));
			command = new DrawCommand(l, model);
		} else if (row.toLowerCase().contains("draw rectangle")) {
			String[] parts=row.split(" ");
			String[] characteristics = parts[4].split(",");
			Rectangle r = new Rectangle(new Point(toInt(characteristics[0]), toInt(characteristics[1])), toInt(characteristics[2]), toInt(characteristics[3]), false, new Color(toInt(characteristics[4])), new Color(toInt(characteristics[5])));
			command = new DrawCommand(r, model);
		} else if (row.toLowerCase().contains("draw circle")) {
			String[] parts=row.split(" ");
			String[] characteristics = parts[4].split(",");
			Circle c = new Circle(new Point(toInt(characteristics[0]), toInt(characteristics[1])), toInt(characteristics[2]), false, new Color(toInt(characteristics[3])), new Color(toInt(characteristics[4])));
			command = new DrawCommand(c, model);
		} else if (row.toLowerCase().contains("draw donut")) {
			String[] parts=row.split(" ");
			String[] characteristics = parts[4].split(",");
			Donut d = new Donut(new Point(toInt(characteristics[0]), toInt(characteristics[1])), toInt(characteristics[2]), toInt(characteristics[3]), false, new Color(toInt(characteristics[4])), new Color(toInt(characteristics[5])));
			command = new DrawCommand(d, model);
		} else if (row.toLowerCase().contains("draw hexagon")) {
			String[] parts=row.split(" ");
			String[] characteristics = parts[4].split(",");
			HexagonAdapter h = new HexagonAdapter();
			h.setX(toInt(characteristics[0]));
			h.setY(toInt(characteristics[1]));
			h.setR(toInt(characteristics[2]));
			h.setColor(new Color(toInt(characteristics[3])));
			h.setInnerColor(new Color(toInt(characteristics[4])));
			command = new DrawCommand(h, model);
		} else if (row.toLowerCase().contains("unselect")) {
			ArrayList<Shape> list = new ArrayList<Shape>();
			
			String[] parts =row.split(" ");
			int index = toInt(parts[6]);
			Shape shape = model.getShape(index);
			list.add(shape);
			frame.getLogContainer().add(0, row);
			fileContent.remove(0);
			
			String ordinalNumber = parts[0];
			
			String nextRow = null;
			if (fileContent.size() > 0) {
				nextRow = fileContent.get(0);
			}
			
			while(nextRow != null) {
				if (nextRow.startsWith(ordinalNumber)) {
					parts =nextRow.split(" ");
					index = toInt(parts[6]);
					shape = model.getShape(index);
					list.add(shape);
					frame.getLogContainer().add(0, nextRow);
					fileContent.remove(0);
					
					if (fileContent.size() > 0) {
						nextRow = fileContent.get(0);
					} else {
						nextRow = null;
					}
				} else {
					nextRow = null;
				}
			}
			
			command = new UnselectCommand(list, model);
			command.execute();
			redoStack.clear();
			undoStack.push(command);
			notifyObserver();
			frame.getView().repaint();
			return;
		} else if (row.toLowerCase().contains("selected")) {
			String[] parts=row.split(" ");
			int index = toInt(parts[6]);
			Shape shape = model.getShape(index);
			command = new SelectCommand(shape, model);
		} else if (row.toLowerCase().contains("edit point")) {
			Shape shape = model.getSelectedShape();
			String[] parts=row.split(" ");
			String[] characteristics = parts[6].split(",");
			Point p = new Point(toInt(characteristics[0]), toInt(characteristics[1]), false, new Color(toInt(characteristics[2])));
			command = new EditCommand(shape, p);
		} else if (row.toLowerCase().contains("edit line")) {
			Shape shape = model.getSelectedShape();
			String[] parts=row.split(" ");
			String[] characteristics = parts[6].split(",");
			Line l = new Line(new Point(toInt(characteristics[0]), toInt(characteristics[1])), new Point(toInt(characteristics[2]), toInt(characteristics[3])), false, new Color(toInt(characteristics[4])));
			command = new EditCommand(shape, l);
		} else if (row.toLowerCase().contains("edit rectangle")) {
			Shape shape = model.getSelectedShape();
			String[] parts=row.split(" ");
			String[] characteristics = parts[6].split(",");
			Rectangle r = new Rectangle(new Point(toInt(characteristics[0]), toInt(characteristics[1])), toInt(characteristics[2]), toInt(characteristics[3]), false, new Color(toInt(characteristics[4])), new Color(toInt(characteristics[5])));
			command = new EditCommand(shape, r);
		} else if (row.toLowerCase().contains("edit circle")) {
			Shape shape = model.getSelectedShape();
			String[] parts=row.split(" ");
			String[] characteristics = parts[6].split(",");
			Circle c = new Circle(new Point(toInt(characteristics[0]), toInt(characteristics[1])), toInt(characteristics[2]), false, new Color(toInt(characteristics[3])), new Color(toInt(characteristics[4])));
			command = new EditCommand(shape, c);
		} else if (row.toLowerCase().contains("edit donut")) {
			Shape shape = model.getSelectedShape();
			String[] parts=row.split(" ");
			String[] characteristics = parts[6].split(",");
			Donut d = new Donut(new Point(toInt(characteristics[0]), toInt(characteristics[1])), toInt(characteristics[2]), toInt(characteristics[3]), false, new Color(toInt(characteristics[4])), new Color(toInt(characteristics[5])));
			command = new EditCommand(shape, d);
		} else if (row.toLowerCase().contains("edit hexagon")) {
			Shape shape = model.getSelectedShape();
			String[] parts=row.split(" ");
			String[] characteristics = parts[6].split(",");
			HexagonAdapter h = new HexagonAdapter();
			h.setX(toInt(characteristics[0]));
			h.setY(toInt(characteristics[1]));
			h.setR(toInt(characteristics[2]));
			h.setColor(new Color(toInt(characteristics[3])));
			h.setInnerColor(new Color(toInt(characteristics[4])));
			command = new EditCommand(shape, h);
		} else if (row.toLowerCase().contains("shift up")) {
			String[] parts=row.split(" ");
			int index = toInt(parts[4]);
			command = new ShiftCommand(index, model, 1);
		} else if (row.toLowerCase().contains("shift down")) {
			String[] parts=row.split(" ");
			int index = toInt(parts[4]);
			command = new ShiftCommand(index, model, 2);
		} else if (row.toLowerCase().contains("shift top")) {
			String[] parts=row.split(" ");
			int index = toInt(parts[4]);
			command = new ShiftCommand(index, model, 3);
		} else if (row.toLowerCase().contains("shift bottom")) {
			String[] parts=row.split(" ");
			int index = toInt(parts[4]);
			command = new ShiftCommand(index, model, 4);
		} else if (row.toLowerCase().contains("undo")) {
			undo();
		} else if (row.toLowerCase().contains("redo")) {
			redo();
		} else if (row.toLowerCase().contains("deleted")) {
			String[] parts =row.split(" ");
			String ordinalNumber = parts[0];
			
			frame.getLogContainer().add(0, row);
			fileContent.remove(0);
			
			String nextRow = null;
			if (fileContent.size() > 0) {
				nextRow = fileContent.get(0);
			}
			
			while(nextRow != null) {
				if (nextRow.startsWith(ordinalNumber)) {
					frame.getLogContainer().add(0, nextRow);
					fileContent.remove(0);
					
					if (fileContent.size() > 0) {
						nextRow = fileContent.get(0);
					} else {
						nextRow = null;
					}
				} else {
					nextRow = null;
				}
			}
			
			command = new DeleteCommand(model.getShapes(), model);
			command.execute();
			redoStack.clear();
			undoStack.push(command);
			notifyObserver();
			frame.getView().repaint();
			return;
		}
		
		if (command != null) {
			frame.getLogContainer().add(0, row);
			command.execute();
			redoStack.clear();
			undoStack.push(command);
		}
		
		fileContent.remove(0);
		frame.getView().repaint();
		notifyObserver();
	}
	
	public void executeRegularCommand(Command command) {
		command.execute();
		redoStack.clear();
		undoStack.push(command);
		fileContent = new ArrayList<String>();
		notifyObserver();
	}


	public void undo() {
		Command command = undoStack.pop();
        command.unexecute();
        redoStack.push(command);
        frame.getView().repaint();
        int nextLogNumber = frame.getLogContainer().getSize() + 1;
        frame.getLogContainer().add(0, nextLogNumber + ". Undo");
        
        notifyObserver();
	}
	public void redo() {
		Command command = redoStack.pop();
        command.execute();
        undoStack.push(command);
        frame.getView().repaint();
        int nextLogNumber = frame.getLogContainer().getSize() + 1;
        frame.getLogContainer().add(0, nextLogNumber + ". Redo");
        notifyObserver();
	}


	@Override
	public void registerObserver(Observer observer) {
		this.observer = observer;
	}


	@Override
	public void notifyObserver() {
		ArrayList<Boolean> changes=new ArrayList<Boolean>();
		
		int selectedNumber = model.getSelectedNumber();
		boolean onlyOneSelected = selectedNumber == 1;
		boolean zeroSelected = selectedNumber == 0;
		boolean moreThanOneSelected = selectedNumber > 1;
		boolean firstSelected = model.getSelected() == 0;
		boolean lastSelected = model.getSelected() == model.getShapes().size()-1;
		boolean undoListEmpty = undoStack.isEmpty();
		boolean redoListEmpty = redoStack.isEmpty();
		boolean drawingEmpty = model.getShapes().isEmpty();
		boolean fileContentEmpty = fileContent.isEmpty();
		
		changes.add(onlyOneSelected);
		changes.add(zeroSelected);
		changes.add(moreThanOneSelected);
		changes.add(firstSelected);
		changes.add(lastSelected);
		changes.add(undoListEmpty);
		changes.add(redoListEmpty);
		changes.add(drawingEmpty);
		changes.add(fileContentEmpty);
		
		this.observer.update(changes);
	}



	

}
