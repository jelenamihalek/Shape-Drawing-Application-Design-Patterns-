package mvc;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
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
        Point click = new Point(e.getX(), e.getY());

        if (frame.getTglbtnSelect().isSelected()) {
            handleSelection(click);
            frame.getView().repaint();
            return;
        }

        handleDrawing(click);
        frame.getView().repaint();
    }
    
    private void handleSelection(Point click) {
        List<Shape> previouslySelected = getSelectedShapes();
        Shape hitShape = findTopMostShape(click);

        if (hitShape != null) {
            toggleSelection(hitShape);
        } else {
            unselectAll(previouslySelected);
        }
    }

    private Shape findTopMostShape(Point click) {
        for (int i = model.getShapes().size() - 1; i >= 0; i--) {
            Shape shape = model.getShapes().get(i);
            if (shape.contains(click.getX(), click.getY())) {
                return shape;
            }
        }
        return null;
    }
    
    private List<Shape> getSelectedShapes() {
        List<Shape> selected = new ArrayList<>();
        for (Shape s : model.getShapes()) {
            if (s.isSelected()) {
                selected.add(s);
            }
        }
        return selected;
    }
    
    private void toggleSelection(Shape shape) {
        if (!shape.isSelected()) {
            executeRegularCommand(new SelectCommand(shape, model));
            logSelect("Selected", shape);
        } else {
        	ArrayList<Shape> list = new ArrayList<>();
        	list.add(shape);
        	executeRegularCommand(new UnselectCommand(list, model));
            logSelect("Unselected", shape);
        }
    }
    
    private void unselectAll(List<Shape> shapes) {
        if (shapes.isEmpty()) return;

        executeRegularCommand(new UnselectCommand(shapes, model));
        for (Shape s : shapes) {
            logSelect("UnSelected", s);
        }
    }
    
    private void logSelect(String action, Shape shape) {
        int next = frame.getLogContainer().getSize() + 1;
        frame.getLogContainer().add(
            0,
            next + ". " + action + " shape " +
            shape.getClass().getSimpleName() +
            " on position " + model.getIndex(shape)
        );
    }
    
    private void handleDrawing(Point click) {
        if (frame.getTglbtnPoint().isSelected()) {
            drawPoint(click);
        } else if (frame.getTglbtnLine().isSelected()) {
            drawLine(click);
        } else if (frame.getTglbtnRectangle().isSelected()) {
            drawRectangle(click);
        } else if (frame.getTglbtnCircle().isSelected()) {
            drawCircle(click);
        } else if (frame.getTglbtnDonut().isSelected()) {
            drawDonut(click);
        } else if (frame.getTglbtnHex().isSelected()) {
            drawHexagon(click);
        }
    }
    
    private void drawPoint(Point click) {
        DlgPoint dlg = new DlgPoint();
        dlg.setPoint(click);
        dlg.setColors(frame.getEdgeColor());
        dlg.setVisible(true);

        if (dlg.getPoint() != null) {
            executeRegularCommand(new DrawCommand(dlg.getPoint(), model));
            logDraw("Draw point", dlg.getPoint());
        }
    }
    
    private void drawLine(Point click) {
        if (lineWaitingForSecondPoint) {
            Line line = new Line(lineFirstPoint, click, false, frame.getEdgeColor());
            executeRegularCommand(new DrawCommand(line, model));
            logDraw("Draw Line", line);
            lineWaitingForSecondPoint = false;
        } else {
            lineFirstPoint = click;
            lineWaitingForSecondPoint = true;
        }
    }
    
    private void drawRectangle(Point click) {
        DlgRectangle dlg = new DlgRectangle();
        dlg.setPoint(click);
        dlg.setColors(frame.getEdgeColor(), frame.getInnerColor());
        dlg.setVisible(true);

        if (dlg.getRectangle() != null) {
            executeRegularCommand(new DrawCommand(dlg.getRectangle(), model));
            logDraw("Draw Rectangle", dlg.getRectangle());
        }
    }
    
    private void logDraw(String action, Object obj) {
        int next = frame.getLogContainer().getSize() + 1;
        frame.getLogContainer().add(0, next + ". " + action + " - " + obj);
    }
    
    private void drawCircle(Point click) {
        DlgCircle dlg = new DlgCircle();
        dlg.setPoint(click);
        dlg.setColors(frame.getEdgeColor(), frame.getInnerColor());
        dlg.setVisible(true);

        if (dlg.getCircle() != null) {
            executeRegularCommand(new DrawCommand(dlg.getCircle(), model));
            logDraw("Draw Circle", dlg.getCircle());
        }
    }
    
    private void drawDonut(Point click) {
        DlgDonut dlg = new DlgDonut();
        dlg.setPoint(click);
        dlg.setColors(frame.getEdgeColor(), frame.getInnerColor());
        dlg.setVisible(true);

        if (dlg.getDonut() != null) {
            executeRegularCommand(new DrawCommand(dlg.getDonut(), model));
            logDraw("Draw Donut", dlg.getDonut());
        }
    }
    
    private void drawHexagon(Point click) {
        DlgHex dlg = new DlgHex();
        dlg.setPoint(click);
        dlg.setColors(frame.getEdgeColor(), frame.getInnerColor());
        dlg.setVisible(true);

        if (dlg.getHexagon() != null) {
            executeRegularCommand(new DrawCommand(dlg.getHexagon(), model));
            logDraw("Draw Hexagon", dlg.getHexagon());
        }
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
	
	public void edit() {
	    int index = model.getSelectedIndex();
	    if (index == -1) return;

	    Shape shape = model.getShape(index);

	    if (shape instanceof Point) {
	        editPoint((Point) shape);
	    } else if (shape instanceof Line) {
	        editLine((Line) shape);
	    } else if (shape instanceof Rectangle) {
	        editRectangle((Rectangle) shape);
	    } else if (shape instanceof Donut) {
	        editDonut((Donut) shape);
	    }
	    else if (shape instanceof Circle) {
	        editCircle((Circle) shape);
	    } else if (shape instanceof HexagonAdapter) {
	        editHexagon((HexagonAdapter) shape);
	    }

	    frame.getView().repaint();
	}
	
	void executeEdit(Shape original, Shape edited, String shapeName) {
	    if (edited == null) return;

	    String before = original.toString();
	    EditCommand command = new EditCommand(original, edited);
	    executeRegularCommand(command);

	    int next = frame.getLogContainer().getSize() + 1;
	    frame.getLogContainer().add(
	        0,
	        next + ". Edit " + shapeName + " - " + before + " - " + edited
	    );
	}
	
	private void editPoint(Point p) {
	    DlgPoint dlg = new DlgPoint();
	    dlg.setPoint(p);
	    dlg.setVisible(true);

	    executeEdit(p, dlg.getPoint(), "Point");
	}
	
	private void editLine(Line l) {
	    DlgLine dlg = new DlgLine();
	    dlg.setLine(l);
	    dlg.setVisible(true);

	    executeEdit(l, dlg.getLine(), "Line");
	}
	
	private void editRectangle(Rectangle r) {
	    DlgRectangle dlg = new DlgRectangle();
	    dlg.setRectangle(r);
	    dlg.setVisible(true);

	    executeEdit(r, dlg.getRectangle(), "Rectangle");
	}
	
	private void editCircle(Circle c) {
	    DlgCircle dlg = new DlgCircle();
	    dlg.setCircle(c);
	    dlg.setVisible(true);

	    executeEdit(c, dlg.getCircle(), "Circle");
	}
	
	private void editDonut(Donut d) {
	    DlgDonut dlg = new DlgDonut();
	    dlg.setDonut(d);
	    dlg.setVisible(true);

	    executeEdit(d, dlg.getDonut(), "Donut");
	}
	
	private void editHexagon(HexagonAdapter h) {
	    DlgHex dlg = new DlgHex();
	    dlg.setHexagon(h);
	    dlg.setVisible(true);

	    executeEdit(h, dlg.getHexagon(), "Hexagon");
	}

	public void shiftUp() {
	    Shape selected = model.getSelectedShape();
	    if (selected == null) return;

	    executeRegularCommand(new ShiftCommand(selected, model, 1));
	    log("Shift up");
	    frame.getView().repaint();
	}

	public void shiftDown() {
	    Shape selected = model.getSelectedShape();
	    if (selected == null) return;

	    executeRegularCommand(new ShiftCommand(selected, model, 2));
	    log("Shift down");
	    frame.getView().repaint();
	}

	public void shiftTop() {
	    Shape selected = model.getSelectedShape();
	    if (selected == null) return;

	    executeRegularCommand(new ShiftCommand(selected, model, 3));
	    log("Shift top");
	    frame.getView().repaint();
	}

	public void shiftBottom() {
	    Shape selected = model.getSelectedShape();
	    if (selected == null) return;

	    executeRegularCommand(new ShiftCommand(selected, model, 4));
	    log("Shift bottom");
	    frame.getView().repaint();
	}

	private void log(String text) {
	    int next = frame.getLogContainer().getSize() + 1;
	    frame.getLogContainer().add(0, next + ". " + text);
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

				getFileContent().clear();
				
		        try (Stream<String> stream = Files.lines(Paths.get(chooser.getSelectedFile().getAbsolutePath()))) {
		            stream.forEach(x -> {
		            	getFileContent().add(x);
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
	    if (getFileContent().isEmpty()) return;

	    String row = getFileContent().get(0);

	    if (handleSpecialCommands(row)) return;

	    Command command = parseCommand(row);

	    if (command != null) {
	        frame.getLogContainer().add(0, row);
	        command.execute();
	        undoStack.push(command);
	        redoStack.clear();
	    }

	    getFileContent().remove(0);
	    frame.getView().repaint();
	    notifyObserver();
	}
	
	private boolean handleSpecialCommands(String row) {
	    String lower = row.toLowerCase();

	    if (lower.contains("undo")) {
	        undo();
	        getFileContent().remove(0);
	        return true;
	    }

	    if (lower.contains("redo")) {
	        redo();
	        getFileContent().remove(0);
	        return true;
	    }

	    if (lower.contains("unselect")) {
	        executeUnselectFromLog(row);
	        return true;
	    }

	    if (lower.contains("deleted")) {
	        executeDeleteFromLog(row);
	        return true;
	    }

	    return false;
	}
	
	private Command parseCommand(String row) {
	    row = row.toLowerCase();

	    if (row.contains("draw point")) return parseDrawPoint(row);
	    if (row.contains("draw line")) return parseDrawLine(row);
	    if (row.contains("draw rectangle")) return parseDrawRectangle(row);
	    if (row.contains("draw circle")) return parseDrawCircle(row);
	    if (row.contains("draw donut")) return parseDrawDonut(row);
	    if (row.contains("draw hexagon")) return parseDrawHexagon(row);

	    if (row.contains("selected")) return parseSelect(row);

	    if (row.contains("edit point")) return parseEditPoint(row);
	    if (row.contains("edit line")) return parseEditLine(row);
	    if (row.contains("edit rectangle")) return parseEditRectangle(row);
	    if (row.contains("edit circle")) return parseEditCircle(row);
	    if (row.contains("edit donut")) return parseEditDonut(row);
	    if (row.contains("edit hexagon")) return parseEditHexagon(row);

	    if (row.contains("shift up")) return parseShift(row, 1);
	    if (row.contains("shift down")) return parseShift(row, 2);
	    if (row.contains("shift top")) return parseShift(row, 3);
	    if (row.contains("shift bottom")) return parseShift(row, 4);

	    return null;
	}
	
	private Command parseDrawPoint(String row) {
	    String[] c = row.split(" ")[4].split(",");
	    Point p = new Point(toInt(c[0]), toInt(c[1]), false, new Color(toInt(c[2])));
	    return new DrawCommand(p, model);
	}

	private Command parseDrawLine(String row) {
	    String[] c = row.split(" ")[4].split(",");
	    Line l = new Line(
	        new Point(toInt(c[0]), toInt(c[1])),
	        new Point(toInt(c[2]), toInt(c[3])),
	        false,
	        new Color(toInt(c[4]))
	    );
	    return new DrawCommand(l, model);
	}

	private Command parseDrawRectangle(String row) {
	    String[] c = row.split(" ")[4].split(",");
	    Rectangle r = new Rectangle(
	        new Point(toInt(c[0]), toInt(c[1])),
	        toInt(c[2]),
	        toInt(c[3]),
	        false,
	        new Color(toInt(c[4])),
	        new Color(toInt(c[5]))
	    );
	    return new DrawCommand(r, model);
	}

	private Command parseDrawCircle(String row) {
	    String[] c = row.split(" ")[4].split(",");
	    Circle circle = new Circle(
	        new Point(toInt(c[0]), toInt(c[1])),
	        toInt(c[2]),
	        false,
	        new Color(toInt(c[3])),
	        new Color(toInt(c[4]))
	    );
	    return new DrawCommand(circle, model);
	}

	private Command parseDrawDonut(String row) {
	    String[] c = row.split(" ")[4].split(",");
	    Donut d = new Donut(
	        new Point(toInt(c[0]), toInt(c[1])),
	        toInt(c[2]),
	        toInt(c[3]),
	        false,
	        new Color(toInt(c[4])),
	        new Color(toInt(c[5]))
	    );
	    return new DrawCommand(d, model);
	}

	private Command parseDrawHexagon(String row) {
	    String[] c = row.split(" ")[4].split(",");
	    HexagonAdapter h = new HexagonAdapter();
	    h.setX(toInt(c[0]));
	    h.setY(toInt(c[1]));
	    h.setR(toInt(c[2]));
	    h.setColor(new Color(toInt(c[3])));
	    h.setInnerColor(new Color(toInt(c[4])));
	    return new DrawCommand(h, model);
	}

	private Command parseEditPoint(String row) {
	    Shape original = model.getSelectedShape();
	    String[] c = row.split(" ")[6].split(",");
	    Point edited = new Point(toInt(c[0]), toInt(c[1]), false, new Color(toInt(c[2])));
	    return new EditCommand(original, edited);
	}

	private Command parseEditLine(String row) {
	    Shape original = model.getSelectedShape();
	    String[] c = row.split(" ")[6].split(",");
	    Line edited = new Line(
	        new Point(toInt(c[0]), toInt(c[1])),
	        new Point(toInt(c[2]), toInt(c[3])),
	        false,
	        new Color(toInt(c[4]))
	    );
	    return new EditCommand(original, edited);
	}

	private Command parseEditRectangle(String row) {
	    Shape original = model.getSelectedShape();
	    String[] c = row.split(" ")[6].split(",");
	    Rectangle edited = new Rectangle(
	        new Point(toInt(c[0]), toInt(c[1])),
	        toInt(c[2]),
	        toInt(c[3]),
	        false,
	        new Color(toInt(c[4])),
	        new Color(toInt(c[5]))
	    );
	    return new EditCommand(original, edited);
	}

	private Command parseEditCircle(String row) {
	    Shape original = model.getSelectedShape();
	    String[] c = row.split(" ")[6].split(",");
	    Circle edited = new Circle(
	        new Point(toInt(c[0]), toInt(c[1])),
	        toInt(c[2]),
	        false,
	        new Color(toInt(c[3])),
	        new Color(toInt(c[4]))
	    );
	    return new EditCommand(original, edited);
	}

	private Command parseEditDonut(String row) {
	    Shape original = model.getSelectedShape();
	    String[] c = row.split(" ")[6].split(",");
	    Donut edited = new Donut(
	        new Point(toInt(c[0]), toInt(c[1])),
	        toInt(c[2]),
	        toInt(c[3]),
	        false,
	        new Color(toInt(c[4])),
	        new Color(toInt(c[5]))
	    );
	    return new EditCommand(original, edited);
	}

	private Command parseEditHexagon(String row) {
	    Shape original = model.getSelectedShape();
	    String[] c = row.split(" ")[6].split(",");
	    HexagonAdapter edited = new HexagonAdapter();
	    edited.setX(toInt(c[0]));
	    edited.setY(toInt(c[1]));
	    edited.setR(toInt(c[2]));
	    edited.setColor(new Color(toInt(c[3])));
	    edited.setInnerColor(new Color(toInt(c[4])));
	    return new EditCommand(original, edited);
	}
	
	private Command parseSelect(String row) {
	    int index = toInt(row.split(" ")[6]);
	    return new SelectCommand(model.getShape(index), model);
	}

	private Command parseShift(String row, int type) {
	    int index = toInt(row.split(" ")[4]);
	    Shape shape = model.getShape(index);
	    return new ShiftCommand(shape, model, type);
	}

	private void executeDeleteFromLog(String row) {
	    String ordinal = row.split(" ")[0];

	    while (!getFileContent().isEmpty() && getFileContent().get(0).startsWith(ordinal)) {
	        frame.getLogContainer().add(0, getFileContent().remove(0));
	    }

	    Command cmd = new DeleteCommand(model.getShapes(), model);
	    cmd.execute();
	    undoStack.push(cmd);
	    redoStack.clear();
	    notifyObserver();
	    frame.getView().repaint();
	}

	private void executeUnselectFromLog(String row) {
	    ArrayList<Shape> list = new ArrayList<>();

	    String ordinal = row.split(" ")[0];

	    while (!getFileContent().isEmpty() && getFileContent().get(0).startsWith(ordinal)) {
	        String current = getFileContent().remove(0);
	        frame.getLogContainer().add(0, current);

	        int index = toInt(current.split(" ")[6]);
	        list.add(model.getShape(index));
	    }

	    Command cmd = new UnselectCommand(list, model);
	    cmd.execute();
	    undoStack.push(cmd);
	    redoStack.clear();
	    notifyObserver();
	    frame.getView().repaint();
	}

	public void executeRegularCommand(Command command) {
		command.execute();
		redoStack.clear();
		undoStack.push(command);
		setFileContent(new ArrayList<String>());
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
		
		int selectedNumber = model.getSelectedCount();
		boolean onlyOneSelected = selectedNumber == 1;
		boolean zeroSelected = selectedNumber == 0;
		boolean moreThanOneSelected = selectedNumber > 1;

		int selectedIndex = model.getSelectedIndex();
		int size = model.getShapes().size();

		boolean firstSelected = onlyOneSelected && selectedIndex == 0;
		boolean lastSelected  = onlyOneSelected && selectedIndex == size - 1;

		boolean undoListEmpty = undoStack.isEmpty();
		boolean redoListEmpty = redoStack.isEmpty();
		boolean drawingEmpty = model.getShapes().isEmpty();
		boolean fileContentEmpty = getFileContent().isEmpty();
		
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

	public ArrayList<String> getFileContent() {
		return fileContent;
	}

	public void setFileContent(ArrayList<String> fileContent) {
		this.fileContent = fileContent;
	}

	public void setModel(MvcModel model) {
		this.model = model;
	}
	public void setFrame(MvcFrame frame) {
		this.frame = frame;
	}
}
