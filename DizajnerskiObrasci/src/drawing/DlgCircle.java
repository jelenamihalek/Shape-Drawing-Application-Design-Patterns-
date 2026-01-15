package drawing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JPanel;

import geometry.Circle;
import geometry.Point;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;

public class DlgCircle extends JDialog {
	
	private JTextField txtX;
	private JTextField txtY;
	private JTextField txtRadius;
	
	private Circle circle = null;
	private Color  innerColor = null, edgeColor=null;
	
	 private JLabel lblX;
	 private JLabel lblY;
	 private JLabel lblRadius;
	 private JButton btnInnerColor;
	 private JButton btnEdgeColor;

	 public DlgCircle() {
		initializeDialog();
        initializeComponents();
        layoutComponents();
        initializeActions();
	}
	
	private void initializeDialog() {
	    setTitle("IT 1/2020 Mina Marusic");
	    setModal(true);
	    setResizable(false);
	    setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
	    setBounds(100, 100, 300, 198);
	    setLocationRelativeTo(null);
	    getContentPane().setLayout(new BorderLayout());
	}
	
	private void initializeComponents() {
        lblX = new JLabel("X koordinata", SwingConstants.CENTER);
        lblY = new JLabel("Y koordinata", SwingConstants.CENTER);
        lblRadius = new JLabel("Radius", SwingConstants.CENTER);

        txtX = new JTextField(10);
        txtY = new JTextField(10);
        txtRadius = new JTextField(10);

        btnInnerColor = new JButton("Inner color");
        btnEdgeColor = new JButton("Edge color");
    }	
	
	private void layoutComponents() {
        JPanel pnlCenter = new JPanel();
        getContentPane().add(pnlCenter, BorderLayout.CENTER);

        GroupLayout layout = new GroupLayout(pnlCenter);
        pnlCenter.setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGroup(layout.createParallelGroup(Alignment.LEADING)
                        .addComponent(lblX, 140, 140, 140)
                        .addComponent(lblY, 140, 140, 140)
                        .addComponent(lblRadius, 140, 140, 140)
                        .addComponent(btnInnerColor))
                    .addGroup(layout.createParallelGroup(Alignment.LEADING)
                        .addComponent(txtX)
                        .addComponent(txtY)
                        .addComponent(txtRadius)
                        .addComponent(btnEdgeColor)))
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(lblX)
                    .addComponent(txtX))
                .addGroup(layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(lblY)
                    .addComponent(txtY))
                .addGroup(layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(lblRadius)
                    .addComponent(txtRadius))
                .addPreferredGap(ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(btnInnerColor)
                    .addComponent(btnEdgeColor))
        );

        JPanel pnlSouth = new JPanel(new FlowLayout());
        getContentPane().add(pnlSouth, BorderLayout.SOUTH);

        JButton btnOk = new JButton("OK");
        JButton btnCancel = new JButton("Cancel");

        pnlSouth.add(btnOk);
        pnlSouth.add(btnCancel);

        btnOk.addActionListener(e -> onConfirm());
        btnCancel.addActionListener(e -> dispose());
    }
	
	private void initializeActions() {
        btnInnerColor.addActionListener(e -> chooseInnerColor());
        btnEdgeColor.addActionListener(e -> chooseEdgeColor());
    }
	
	private void chooseInnerColor() {
        innerColor = JColorChooser.showDialog(
                this,
                "Izaberite boju unutrašnjosti",
                innerColor
        );

        if (innerColor == null) {
            innerColor = Color.WHITE;
        }
    }

    private void chooseEdgeColor() {
        edgeColor = JColorChooser.showDialog(
                this,
                "Izaberite boju ivice",
                edgeColor
        );

        if (edgeColor == null) {
            edgeColor = Color.BLACK;
        }
    }

    void onConfirm() {
        try {
            int x = Integer.parseInt(txtX.getText());
            int y = Integer.parseInt(txtY.getText());
            int radius = Integer.parseInt(txtRadius.getText());

            if (!isInputValid(x, y, radius)) {
                showError("Uneli ste pogrešne podatke!");
                return;
            }

            if (innerColor == null || edgeColor == null) {
                showError("Izaberite boje!");
                return;
            }

            circle = new Circle(
                    new Point(x, y),
                    radius,
                    false,
                    edgeColor,
                    innerColor
            );

            dispose();

        } catch (NumberFormatException ex) {
            showError("Unesite ispravne numeričke vrednosti!");
        }
    }
    
    boolean isInputValid(int x, int y, int radius) {
        return x >= 0 && y >= 0 && radius > 0;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Greška",
                JOptionPane.ERROR_MESSAGE
        );
    }
    
	public Circle getCircle() {
		return circle;
	}
	
	public void setPoint(Point point) {
		txtX.setText("" + point.getX());
		txtY.setText("" + point.getY());
	}
	
	public void setColors(Color edgeColor, Color innerColor) {
		this.edgeColor=edgeColor;
		this.innerColor = innerColor;
	}
	
	public void setCircle(Circle circle) {
		txtX.setText("" + circle.getCenter().getX());
		txtY.setText("" + circle.getCenter().getY());
		txtRadius.setText("" + circle.getRadius());
		
		innerColor = circle.getInnerColor();
		edgeColor = circle.getColor();
	}

	public JTextField getTxtX() {
		return txtX;
	}

	public void setTxtX(JTextField txtX) {
		this.txtX = txtX;
	}

	public JTextField getTxtY() {
		return txtY;
	}

	public void setTxtY(JTextField txtY) {
		this.txtY = txtY;
	}

	public JTextField getTxtRadius() {
		return txtRadius;
	}

	public void setTxtRadius(JTextField txtRadius) {
		this.txtRadius = txtRadius;
	}
	

}

