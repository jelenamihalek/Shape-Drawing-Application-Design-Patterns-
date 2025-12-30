package mvc;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JToggleButton;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.EmptyBorder;

import drawing.DlgCircle;
import drawing.DlgDonut;
import drawing.DlgLine;
import drawing.DlgPoint;
import drawing.DlgRectangle;
import geometry.Circle;
import geometry.Donut;
import geometry.Line;
import geometry.Point;
import geometry.Rectangle;
import geometry.Shape;
import patterns.observer.Observer;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.AbstractAction;
import javax.swing.Action;

public class MvcFrame extends JFrame implements Observer {
	
	private JPanel pnlDrawing = new MvcView();
//	private JPanel pnlDrawing = new JPanel();
	private ButtonGroup btnsShapes = new ButtonGroup();
	
	private JToggleButton btnOperationEditOrDelete = new JToggleButton("Select");
	private JButton btnActionEdit = new JButton("Modify");
	private JButton btnActionDelete = new JButton("Delete");
	private JToggleButton tglbtnPoint = new JToggleButton("Point");
	private JToggleButton tglbtnLine = new JToggleButton("Line");
	private JToggleButton tglbtnRectangle = new JToggleButton("Rectangle");
	private JToggleButton tglbtnCircle = new JToggleButton("Circle");
	private JToggleButton tglbtnDonut = new JToggleButton("Donut");
	private JToggleButton tglbtnHex = new JToggleButton("Hex");
	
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
	
	private Color edgeColor = Color.BLACK, innerColor = Color.WHITE;
	
	private MvcController controller;
	private JPanel contentPane;
	private final JMenuBar menuBar = new JMenuBar();
	private final JMenu mnColor = new JMenu("Colors");
	private final JMenuItem mntmEdge = new JMenuItem("Edge");
	private final JMenuItem mntmInside = new JMenuItem("Inside");
	private final Action action = new SwingAction();
	private final DefaultListModel<String> defListMod;
	
	public MvcFrame() {
		setTitle("IT 1/2020 Mina Marusic ");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 964, 655);
		setLocationRelativeTo(null);
		setMinimumSize(new Dimension(1100, 700));
		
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
		
		mnColor.add(mntmEdge);
		
		mntmInside.setForeground(innerColor);
		mntmInside.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				innerColor = JColorChooser.showDialog(null, "Select inner color", innerColor);
				if (innerColor == null) innerColor = Color.BLACK;
				mntmInside.setForeground(innerColor);
			}
		});
		
		mnColor.add(mntmInside);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);
		
		contentPane.add(pnlDrawing, BorderLayout.CENTER);
		
		JPanel pnlTop = new JPanel();
		contentPane.add(pnlTop, BorderLayout.NORTH);
		tglbtnPoint.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		
		tglbtnPoint.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnsShapes.add(tglbtnPoint);
		tglbtnLine.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		
		tglbtnLine.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnsShapes.add(tglbtnLine);
		tglbtnRectangle.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		
		tglbtnRectangle.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnsShapes.add(tglbtnRectangle);
		tglbtnCircle.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		
		tglbtnCircle.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnsShapes.add(tglbtnCircle);
		tglbtnDonut.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		
		tglbtnDonut.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnsShapes.add(tglbtnDonut);
		tglbtnHex.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		
		tglbtnHex.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnsShapes.add(tglbtnHex);
		btnShiftUp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.shiftUp();
			}
		});
		
		btnShiftUp.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		btnShiftUp.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnShiftDown.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.shiftDown();
			}
		});
		
		btnShiftDown.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		btnShiftDown.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnShiftTop.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.shiftTop();
			}
		});
		
		btnShiftTop.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		btnShiftTop.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnShiftBottom.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.shiftBottom();
			}
		});
		
		btnShiftBottom.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		btnShiftBottom.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnUndo.setBackground(new Color(255, 255, 0));
		btnUndo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.undo();
			}
		});
		
		btnUndo.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		btnUndo.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnRedo.setBackground(new Color(0, 255, 0));
		btnRedo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.redo();
			}
		});
		
		btnRedo.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		btnRedo.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		
		btnSaveComplete.setBackground(new Color(255, 255, 0));
		btnSaveComplete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.saveComplete();
			}
		});
		
		btnSaveComplete.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		btnSaveComplete.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnReadComplete.setBackground(new Color(255, 255, 0));
		btnReadComplete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.readComplete();
			}
		});
		
		btnReadComplete.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		btnReadComplete.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnSaveText.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.saveText();
			}
		});
		btnSaveText.setBackground(new Color(0, 255, 0));
		
		btnSaveText.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		btnSaveText.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnReadText.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.readText();
			}
		});
		btnReadText.setBackground(new Color(0, 255, 0));
		
		btnReadText.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		btnReadText.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnNextCommand.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.nextCommand();
			}
		});
		btnNextCommand.setBackground(new Color(255, 0, 0));
		
		btnNextCommand.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		btnNextCommand.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnNextCommand.setVisible(false);
		
		pnlDrawing.addMouseListener(pnlDrawingClickListener());
		pnlTop.setLayout(new BorderLayout(0, 0));
		
		JPanel pnlTopUpper = new JPanel();
		
		pnlTopUpper.add(tglbtnPoint);
		pnlTopUpper.add(tglbtnLine);
		pnlTopUpper.add(tglbtnRectangle);
		pnlTopUpper.add(tglbtnCircle);
		pnlTopUpper.add(tglbtnDonut);
		pnlTopUpper.add(tglbtnHex);
		
		pnlTop.add(pnlTopUpper, BorderLayout.NORTH);
		
		JPanel pnlTopCeneter = new JPanel();
		pnlTopCeneter.add(btnShiftUp);
		pnlTopCeneter.add(btnShiftDown);
		pnlTopCeneter.add(btnShiftTop);
		pnlTopCeneter.add(btnShiftBottom);
		pnlTopCeneter.add(btnUndo);
		pnlTopCeneter.add(btnRedo);
		
		pnlTop.add(pnlTopCeneter, BorderLayout.CENTER);
		
		JPanel pnlTopBottom = new JPanel();
		pnlTopBottom.add(btnSaveComplete);
		pnlTopBottom.add(btnReadComplete);
		pnlTopBottom.add(btnSaveText);
		pnlTopBottom.add(btnReadText);
		pnlTopBottom.add(btnNextCommand);
		
		pnlTop.add(pnlTopBottom, BorderLayout.SOUTH);
		
		JPanel pnlBottom = new JPanel();
		
		btnActionEdit.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		
		btnActionEdit.addActionListener(btnActionEditClickListener());
		btnActionEdit.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		btnOperationEditOrDelete.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		
		btnOperationEditOrDelete.setAlignmentX(Component.CENTER_ALIGNMENT);
		btnsShapes.add(btnOperationEditOrDelete);
	
		btnActionDelete.setFont(new Font("Tw Cen MT", Font.PLAIN, 17));
		
		btnActionDelete.addActionListener(btnActionDeleteClickListener());
		btnActionDelete.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		JPanel pnlBottomTop = new JPanel();
		
		pnlBottomTop.add(btnOperationEditOrDelete);
		pnlBottomTop.add(btnActionEdit);
		pnlBottomTop.add(btnActionDelete);
		pnlBottom.setLayout(new BorderLayout(0, 0));
		
		JPanel pnlBottomCenter = new JPanel();
		pnlBottomCenter.setLayout(new GridLayout());
		
		JScrollPane sp= new JScrollPane();
		
		JList<String> list= new JList<String>();
		sp.setViewportView(list);
		
		defListMod = new DefaultListModel<String>();
		list.setModel(defListMod);
		
		pnlBottomCenter.add(sp);
		
		pnlBottom.add(pnlBottomTop, BorderLayout.NORTH);
		pnlBottom.add(pnlBottomCenter, BorderLayout.CENTER);
		
		contentPane.add(pnlBottom, BorderLayout.SOUTH);
	}

	private MouseAdapter pnlDrawingClickListener() {
		return new MouseAdapter() {
			
			@Override
			public void mouseClicked(MouseEvent e) {
				controller.mouseClicked(e);
			}
		};
	}

	private ActionListener btnActionEditClickListener() {
		return new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.edit();
			}
		};
	}
	private ActionListener btnActionDeleteClickListener() {
		return new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.delete();
			}
		};
	}
	
	public void setController(MvcController controller) {
		this.controller = controller;
		this.controller.registerObserver(this);
		this.controller.notifyObserver();
	}
	
	public MvcView getView() {
		return (MvcView)this.pnlDrawing;
	}

	private class SwingAction extends AbstractAction {
		public SwingAction() {
			putValue(NAME, "SwingAction");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}
		public void actionPerformed(ActionEvent e) {
		}
	}

	public Color getEdgeColor() {
		return edgeColor;
	}

	public void setEdgeColor(Color edgeColor) {
		this.edgeColor = edgeColor;
	}

	public Color getInnerColor() {
		return innerColor;
	}

	public void setInnerColor(Color innerColor) {
		this.innerColor = innerColor;
	}

	public JToggleButton getBtnOperationEditOrDelete() {
		return btnOperationEditOrDelete;
	}

	public JToggleButton getTglbtnPoint() {
		return tglbtnPoint;
	}

	public JToggleButton getTglbtnLine() {
		return tglbtnLine;
	}

	public JToggleButton getTglbtnRectangle() {
		return tglbtnRectangle;
	}

	public JToggleButton getTglbtnCircle() {
		return tglbtnCircle;
	}

	public JToggleButton getTglbtnDonut() {
		return tglbtnDonut;
	}
	
	public JToggleButton getTglbtnHex() {
		return tglbtnHex;
	}
	
	public JToggleButton getTglbtnSelect() {
		return btnOperationEditOrDelete;
	}
	
	public DefaultListModel<String> getLogContainer() {
		return defListMod;
	}

	@Override
	public void update(ArrayList<Boolean> changes) {
		boolean onlyOneSelected = changes.get(0);
		boolean zeroSelected = changes.get(1);
		boolean moreThanOneSelected = changes.get(2);
		boolean firstSelected = changes.get(3);
		boolean lastSelected = changes.get(4);
		boolean undoListEmpty = changes.get(5);
		boolean redoListEmpty = changes.get(6);
		boolean drawingEmpty = changes.get(7);
		boolean fileContentEmpty = changes.get(8);
		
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
		
		if (undoListEmpty) {
			btnUndo.setEnabled(false);
		} else {
			btnUndo.setEnabled(true);
		}
		
		if (redoListEmpty) {
			btnRedo.setEnabled(false);
		} else {
			btnRedo.setEnabled(true);
		}
		
		if (drawingEmpty) {
			btnOperationEditOrDelete.setEnabled(false);
		} else {
			btnOperationEditOrDelete.setEnabled(true);
		}
		
		if (undoListEmpty && redoListEmpty) {
			btnSaveComplete.setEnabled(false);
			btnSaveText.setEnabled(false);
		} else {
			btnSaveComplete.setEnabled(true);
			btnSaveText.setEnabled(true);	
		}
		
		if (fileContentEmpty) {
			btnNextCommand.setVisible(false);
		} else {
			btnNextCommand.setVisible(true);
		}
	}
	
}