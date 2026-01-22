package mvc;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import patterns.observer.Observer;

public class MvcFrame extends JFrame implements Observer {

    private JPanel contentPane;
    private JPanel pnlDrawing = new MvcView();

    private ButtonGroup btnsShapes = new ButtonGroup();

    private JToggleButton btnOperationEditOrDelete = new JToggleButton("Select");
    private JToggleButton tglbtnPoint = new JToggleButton("Point");
    private JToggleButton tglbtnLine = new JToggleButton("Line");
    private JToggleButton tglbtnRectangle = new JToggleButton("Rectangle");
    private JToggleButton tglbtnCircle = new JToggleButton("Circle");
    private JToggleButton tglbtnDonut = new JToggleButton("Donut");
    private JToggleButton tglbtnHex = new JToggleButton("Hex");

    private JButton btnActionEdit = new JButton("Modify");
    private JButton btnActionDelete = new JButton("Delete");

    private JButton btnShiftUp = new JButton("Shift up");
    private JButton btnShiftDown = new JButton("Shift down");
    private JButton btnShiftTop = new JButton("Shift top");
    private JButton btnShiftBottom = new JButton("Shift bottom");

    private JButton btnUndo = new JButton("Undo");
    private JButton btnRedo = new JButton("Redo");

    private JButton btnSaveComplete = new JButton("Save complete");
    private JButton btnReadComplete = new JButton("Read complete");
    private JButton btnSaveText = new JButton("Save text");
    private JButton btnReadText = new JButton("Read text");
    private JButton btnNextCommand = new JButton("Next");

    private Color edgeColor = Color.BLACK;
    private Color innerColor = Color.WHITE;

    private MvcController controller;

    private JMenuBar menuBar = new JMenuBar();
    private JMenu mnColor = new JMenu("Colors");
    private JMenuItem mntmEdge = new JMenuItem("Edge");
    private JMenuItem mntmInside = new JMenuItem("Inside");

    private DefaultListModel<String> defListMod = new DefaultListModel<>();

    public MvcFrame() {
        initializeFrame();
        initializeMenu();
        initializeDrawingPanel();
        initializeTopPanel();
        initializeBottomPanel();
        initializeListeners();
    }

    private void initializeFrame() {
        setTitle("IT 1/2020 Mina Marusic");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 964, 655);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1100, 700));

        contentPane = new JPanel(new BorderLayout());
        contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        setContentPane(contentPane);
    }

    private void initializeMenu() {
        setJMenuBar(menuBar);
        menuBar.add(mnColor);

        mntmEdge.setForeground(edgeColor);
        mntmEdge.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                edgeColor = JColorChooser.showDialog(null, "Select edge color", edgeColor);
                if (edgeColor == null) edgeColor = Color.BLACK;
                mntmEdge.setForeground(edgeColor);
            }
        });

        mntmInside.setForeground(innerColor);
        mntmInside.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                innerColor = JColorChooser.showDialog(null, "Select inner color", innerColor);
                if (innerColor == null) innerColor = Color.WHITE;
                mntmInside.setForeground(innerColor);
            }
        });

        mnColor.add(mntmEdge);
        mnColor.add(mntmInside);
    }

    private void initializeDrawingPanel() {
        contentPane.add(pnlDrawing, BorderLayout.CENTER);
        pnlDrawing.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                controller.mouseClicked(e);
            }
        });
    }

    private void initializeTopPanel() {
        JPanel pnlTop = new JPanel(new BorderLayout());
        pnlTop.add(createShapePanel(), BorderLayout.NORTH);
        pnlTop.add(createShiftPanel(), BorderLayout.CENTER);
        pnlTop.add(createFilePanel(), BorderLayout.SOUTH);
        contentPane.add(pnlTop, BorderLayout.NORTH);
    }

    private JPanel createShapePanel() {
        JPanel panel = new JPanel();
        addToggle(btnOperationEditOrDelete);
        addToggle(tglbtnPoint);
        addToggle(tglbtnLine);
        addToggle(tglbtnRectangle);
        addToggle(tglbtnCircle);
        addToggle(tglbtnDonut);
        addToggle(tglbtnHex);

        panel.add(btnOperationEditOrDelete);
        panel.add(tglbtnPoint);
        panel.add(tglbtnLine);
        panel.add(tglbtnRectangle);
        panel.add(tglbtnCircle);
        panel.add(tglbtnDonut);
        panel.add(tglbtnHex);
        return panel;
    }

    private JPanel createShiftPanel() {
        JPanel panel = new JPanel();
        panel.add(btnShiftUp);
        panel.add(btnShiftDown);
        panel.add(btnShiftTop);
        panel.add(btnShiftBottom);
        panel.add(btnUndo);
        panel.add(btnRedo);
        return panel;
    }

    private JPanel createFilePanel() {
        JPanel panel = new JPanel();
        panel.add(btnSaveComplete);
        panel.add(btnReadComplete);
        panel.add(btnSaveText);
        panel.add(btnReadText);
        panel.add(btnNextCommand);
        btnNextCommand.setVisible(false);
        return panel;
    }

    private void initializeBottomPanel() {
        JPanel pnlBottom = new JPanel(new BorderLayout());

        JPanel pnlActions = new JPanel();
        pnlActions.add(btnOperationEditOrDelete);
        pnlActions.add(btnActionEdit);
        pnlActions.add(btnActionDelete);

        JList<String> list = new JList<>(defListMod);
        JScrollPane scrollPane = new JScrollPane(list);

        pnlBottom.add(pnlActions, BorderLayout.NORTH);
        pnlBottom.add(scrollPane, BorderLayout.CENTER);

        contentPane.add(pnlBottom, BorderLayout.SOUTH);
    }

    private void initializeListeners() {
        btnActionEdit.addActionListener(e -> controller.edit());
        btnActionDelete.addActionListener(e -> controller.delete());

        btnShiftUp.addActionListener(e -> controller.shiftUp());
        btnShiftDown.addActionListener(e -> controller.shiftDown());
        btnShiftTop.addActionListener(e -> controller.shiftTop());
        btnShiftBottom.addActionListener(e -> controller.shiftBottom());

        btnUndo.addActionListener(e -> controller.undo());
        btnRedo.addActionListener(e -> controller.redo());

        btnSaveComplete.addActionListener(e -> controller.saveComplete());
        btnReadComplete.addActionListener(e -> controller.readComplete());
        btnSaveText.addActionListener(e -> controller.saveText());
        btnReadText.addActionListener(e -> controller.readText());
        btnNextCommand.addActionListener(e -> controller.nextCommand());
    }

    private void addToggle(JToggleButton btn) {
        btn.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
        btnsShapes.add(btn);
    }

    public void setController(MvcController controller) {
        this.controller = controller;
        controller.registerObserver(this);
        controller.notifyObserver();
    }

    public MvcView getView() {
        return (MvcView) pnlDrawing;
    }

    public DefaultListModel<String> getLogContainer() {
        return defListMod;
    }

    public Color getEdgeColor() {
        return edgeColor;
    }

    public Color getInnerColor() {
        return innerColor;
    }

    public JToggleButton getTglbtnSelect() {
        return btnOperationEditOrDelete;
    }

    public JToggleButton getTglbtnPoint() { return tglbtnPoint; }
    public JToggleButton getTglbtnLine() { return tglbtnLine; }
    public JToggleButton getTglbtnRectangle() { return tglbtnRectangle; }
    public JToggleButton getTglbtnCircle() { return tglbtnCircle; }
    public JToggleButton getTglbtnDonut() { return tglbtnDonut; }
    public JToggleButton getTglbtnHex() { return tglbtnHex; }

    @Override
    public void update(ArrayList<Boolean> changes) {
        boolean onlyOneSelected = changes.get(0);
        boolean zeroSelected = changes.get(1);
        boolean moreThanOneSelected = changes.get(2);
        boolean firstSelected = changes.get(3);
        boolean lastSelected = changes.get(4);
        boolean undoEmpty = changes.get(5);
        boolean redoEmpty = changes.get(6);
        boolean drawingEmpty = changes.get(7);
        boolean fileEmpty = changes.get(8);
        
        if (zeroSelected) {
			btnActionEdit.setEnabled(false);
			btnActionDelete.setEnabled(false);
			btnShiftUp.setEnabled(false);
			btnShiftDown.setEnabled(false);
			btnShiftTop.setEnabled(false);
			btnShiftBottom.setEnabled(false);
		}

        if (onlyOneSelected) {
			btnActionEdit.setEnabled(true);
			btnActionDelete.setEnabled(true);
			
			if (firstSelected) {
				btnShiftUp.setEnabled(true);
				btnShiftDown.setEnabled(false);
				btnShiftTop.setEnabled(true);
				btnShiftBottom.setEnabled(false);
			} else if (lastSelected) {
				btnShiftUp.setEnabled(false);
				btnShiftDown.setEnabled(true);
				btnShiftTop.setEnabled(false);
				btnShiftBottom.setEnabled(true);
			} else {
				btnShiftUp.setEnabled(true);
				btnShiftDown.setEnabled(true);
				btnShiftTop.setEnabled(true);
				btnShiftBottom.setEnabled(true);
			}
		}
        
        if (moreThanOneSelected) {
			btnActionEdit.setEnabled(false);
			btnActionDelete.setEnabled(true);
			btnShiftUp.setEnabled(false);
			btnShiftDown.setEnabled(false);
			btnShiftTop.setEnabled(false);
			btnShiftBottom.setEnabled(false);
		}
        btnActionEdit.setEnabled(onlyOneSelected);
        btnActionDelete.setEnabled(!zeroSelected);


        btnUndo.setEnabled(!undoEmpty);
        btnRedo.setEnabled(!redoEmpty);

        btnOperationEditOrDelete.setEnabled(!drawingEmpty);
        btnSaveComplete.setEnabled(!undoEmpty || !redoEmpty);
        btnSaveText.setEnabled(!undoEmpty || !redoEmpty);
        btnNextCommand.setVisible(!fileEmpty);
        
    }
}
