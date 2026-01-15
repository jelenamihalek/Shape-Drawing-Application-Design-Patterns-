package drawing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;

import geometry.Donut;
import geometry.Point;

public class DlgDonut extends JDialog {

    private JTextField txtX;
    private JTextField txtY;
    private JTextField txtRadius;
    private JTextField txtInnerRadius;

    private Donut donut;
    private Color edgeColor;
    private Color innerColor;

    private JLabel lblX;
    private JLabel lblY;
    private JLabel lblRadius;
    private JLabel lblInnerRadius;

    private JButton btnEdgeColor;
    private JButton btnInnerColor;

    public DlgDonut() {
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
        setBounds(100, 100, 300, 230);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout());
    }

    private void initializeComponents() {
        lblX = new JLabel("X koordinata", SwingConstants.CENTER);
        lblY = new JLabel("Y koordinata", SwingConstants.CENTER);
        lblRadius = new JLabel("Radius", SwingConstants.CENTER);
        lblInnerRadius = new JLabel("Inner radius", SwingConstants.CENTER);

        txtX = new JTextField(10);
        txtY = new JTextField(10);
        txtRadius = new JTextField(10);
        txtInnerRadius = new JTextField(10);

        btnEdgeColor = new JButton("Edge color");
        btnInnerColor = new JButton("Inner color");
    }

    private void layoutComponents() {
        JPanel pnlCenter = new JPanel();
        getContentPane().add(pnlCenter, BorderLayout.CENTER);

        GroupLayout layout = new GroupLayout(pnlCenter);
        pnlCenter.setLayout(layout);

        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(Alignment.LEADING)
                    .addComponent(lblX)
                    .addComponent(lblY)
                    .addComponent(lblRadius)
                    .addComponent(lblInnerRadius)
                    .addComponent(btnEdgeColor))
                .addGroup(layout.createParallelGroup(Alignment.LEADING)
                    .addComponent(txtX)
                    .addComponent(txtY)
                    .addComponent(txtRadius)
                    .addComponent(txtInnerRadius)
                    .addComponent(btnInnerColor))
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
                .addGroup(layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(lblInnerRadius)
                    .addComponent(txtInnerRadius))
                .addPreferredGap(ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(btnEdgeColor)
                    .addComponent(btnInnerColor))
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
        btnInnerColor.addActionListener(e -> chooseInnerColor());
    }

    private void chooseEdgeColor() {
        edgeColor = JColorChooser.showDialog(this, "Izaberite boju ivice", edgeColor);
        if (edgeColor == null) {
            edgeColor = Color.BLACK;
        }
    }

    private void chooseInnerColor() {
        innerColor = JColorChooser.showDialog(this, "Izaberite boju unutrašnjosti", innerColor);
        if (innerColor == null) {
            innerColor = Color.WHITE;
        }
    }

    void onConfirm() {
        try {
            int x = Integer.parseInt(txtX.getText());
            int y = Integer.parseInt(txtY.getText());
            int radius = Integer.parseInt(txtRadius.getText());
            int innerRadius = Integer.parseInt(txtInnerRadius.getText());

            if (!isInputValid(x, y, radius, innerRadius)) {
                showError("Uneli ste pogrešne podatke!");
                return;
            }

            donut = new Donut(
                    new Point(x, y),
                    radius,
                    innerRadius,
                    false,
                    edgeColor,
                    innerColor
            );

            dispose();

        } catch (NumberFormatException ex) {
            showError("Unesite ispravne numeričke vrednosti!");
        }
    }

    boolean isInputValid(int x, int y, int radius, int innerRadius) {
        return x >= 0 &&
               y >= 0 &&
               radius > 0 &&
               innerRadius > 0 &&
               innerRadius < radius;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Greška", JOptionPane.ERROR_MESSAGE);
    }

    void setInputValues(String x, String y, String radius, String innerRadius) {
        txtX.setText(x);
        txtY.setText(y);
        txtRadius.setText(radius);
        txtInnerRadius.setText(innerRadius);
    }

	public Donut getDonut() {
		return donut;
	}
	
	public void setPoint(Point point) {
		txtX.setText("" + point.getX());
		txtY.setText("" + point.getY());
	}
	
	public void setColors(Color edgeColor, Color innerColor) {
		this.edgeColor = edgeColor;
		this.innerColor = innerColor;
	}
	
	public void setDonut(Donut donut) {
		txtX.setText("" + donut.getCenter().getX());
		txtY.setText("" + donut.getCenter().getY());
		txtRadius.setText("" + donut.getRadius());
		txtInnerRadius.setText("" + donut.getInnerRadius());
		edgeColor = donut.getColor();
		innerColor = donut.getInnerColor();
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

	public JTextField getTxtInnerRadius() {
		return txtInnerRadius;
	}

	public void setTxtInnerRadius(JTextField txtInnerRadius) {
		this.txtInnerRadius = txtInnerRadius;
	}
	
}
