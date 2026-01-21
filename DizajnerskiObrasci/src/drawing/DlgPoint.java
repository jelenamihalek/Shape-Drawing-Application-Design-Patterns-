package drawing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JPanel;

import geometry.Point;

import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;

public class DlgPoint extends JDialog {
	
	private JTextField txtX;
	private JTextField txtY;
	
	private Point point = null;
	private Color edgeColor = null, innerColor = null;
	private JLabel lblX;
	private JLabel lblY;
	private JButton btnEdgeColor;
	
	public DlgPoint() {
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
        setBounds(100, 100, 300, 170);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());
    }

    private void initializeComponents() {
        lblX = new JLabel("X koordinata", SwingConstants.CENTER);
        lblY = new JLabel("Y koordinata", SwingConstants.CENTER);

        txtX = new JTextField(10);
        txtY = new JTextField(10);

        btnEdgeColor = new JButton("Izaberite boju");
    }

    private void layoutComponents() {
        JPanel pnlCenter = new JPanel();
        getContentPane().add(pnlCenter, BorderLayout.CENTER);

        GroupLayout layout = new GroupLayout(pnlCenter);
        pnlCenter.setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblX, 140, 140, 140)
                    .addComponent(txtX))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblY, 140, 140, 140)
                    .addComponent(txtY))
                .addGroup(layout.createSequentialGroup()
                    .addGap(80)
                    .addComponent(btnEdgeColor))
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(lblX)
                    .addComponent(txtX))
                .addGroup(layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(lblY)
                    .addComponent(txtY))
                .addPreferredGap(ComponentPlacement.UNRELATED)
                .addComponent(btnEdgeColor)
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
        btnEdgeColor.addActionListener(e -> chooseEdgeColor());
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

    private void onConfirm() {
    	try {
            if (applyPointFromInput()) {
                dispose();
            }
        } catch (NumberFormatException e) {
            showError("Unesite ispravne numeričke vrednosti!");
        }
    }

    private boolean applyPointFromInput() {
        int x = Integer.parseInt(txtX.getText());
        int y = Integer.parseInt(txtY.getText());

        if (!isInputValid(x, y)) {
            showError("Uneli ste pogrešne podatke!");
            return false;
        }

        if (edgeColor == null) {
            showError("Izaberite boju!");
            return false;
        }

        if (point == null) {
            point = new Point(x, y, false, edgeColor);
        } else {
            point.setX(x);
            point.setY(y);
            point.setColor(edgeColor);
        }

        return true;
    }
    
    void confirmForTest() {
        onConfirm();
    }
    
    private boolean isInputValid(int x, int y) {
        return x >= 0 && y >= 0;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Greška",
                JOptionPane.ERROR_MESSAGE
        );
    }

	public Point getPoint() {
		return point;
	}
	public void setColors(Color edgeColor) {
		this.edgeColor = edgeColor;
	}
	
	public void setPoint(Point point) {
		txtX.setText("" + point.getX());
		txtY.setText("" + point.getY());
		edgeColor = point.getColor();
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

	public Color getEdgeColor() {
		return edgeColor;
	}

	public void setEdgeColor(Color edgeColor) {
		this.edgeColor = edgeColor;
	}
}
