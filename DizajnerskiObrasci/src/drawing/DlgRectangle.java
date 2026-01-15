package drawing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JDialog;
import javax.swing.JPanel;

import geometry.Point;
import geometry.Rectangle;

import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class DlgRectangle extends JDialog {
	
	private JTextField txtX;
	private JTextField txtY;
	private JTextField txtHeight;
	private JTextField txtWidth;
	
	private Rectangle rectangle = null;
	private Color edgeColor = null, innerColor = null;
	
	private JButton btnOk;
    private JButton btnCancel;
    private JButton btnEdgeColor;
    private JButton btnInnerColor;

	public DlgRectangle() {
        initializeDialog();
        initializeComponents();
        layoutComponents();
        initializeActions();
    }

    private void initializeDialog() {
        setTitle("IT 1-2020 Mina Marusic");
        setModal(true);
        setResizable(false);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 300, 210);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    private void initializeComponents() {
        txtX = new JTextField(10);
        txtY = new JTextField(10);
        txtWidth = new JTextField(10);
        txtHeight = new JTextField(10);

        btnOk = new JButton("OK");
        btnCancel = new JButton("EXIT");
        btnEdgeColor = new JButton("Edge color");
        btnInnerColor = new JButton("Inner color");
    }

    private void layoutComponents() {
        JPanel pnlCenter = new JPanel(new java.awt.GridLayout(5, 2));
        add(pnlCenter, BorderLayout.CENTER);

        pnlCenter.add(new JLabel("X koordinata", SwingConstants.CENTER));
        pnlCenter.add(txtX);

        pnlCenter.add(new JLabel("Y koordinata", SwingConstants.CENTER));
        pnlCenter.add(txtY);

        pnlCenter.add(new JLabel("Širina", SwingConstants.CENTER));
        pnlCenter.add(txtWidth);

        pnlCenter.add(new JLabel("Visina", SwingConstants.CENTER));
        pnlCenter.add(txtHeight);

        pnlCenter.add(btnEdgeColor);
        pnlCenter.add(btnInnerColor);

        JPanel pnlSouth = new JPanel(new FlowLayout());
        pnlSouth.add(btnOk);
        pnlSouth.add(btnCancel);

        add(pnlSouth, BorderLayout.SOUTH);
    }

    private void initializeActions() {
        btnEdgeColor.addActionListener(e -> chooseEdgeColor());
        btnInnerColor.addActionListener(e -> chooseInnerColor());

        btnOk.addActionListener(e -> {
            confirmForTest();
            if (rectangle != null) {
                dispose();
            } else {
                showError("Uneli ste pogrešne podatke!");
            }
        });

        btnCancel.addActionListener(e -> dispose());
    }

    void confirmForTest() {
        try {
            int x = Integer.parseInt(txtX.getText());
            int y = Integer.parseInt(txtY.getText());
            int width = Integer.parseInt(txtWidth.getText());
            int height = Integer.parseInt(txtHeight.getText());

            if (!isInputValid(x, y, width, height)) {
                rectangle = null;
                return;
            }

            if (edgeColor == null) {
                edgeColor = Color.BLACK;
            }
            if (innerColor == null) {
                innerColor = Color.WHITE;
            }

            rectangle = new Rectangle(
                    new Point(x, y),
                    width,
                    height,
                    false,
                    edgeColor,
                    innerColor
            );

        } catch (NumberFormatException e) {
            rectangle = null;
        }
    }

    private boolean isInputValid(int x, int y, int width, int height) {
        return x >= 0 && y >= 0 && width > 0 && height > 0;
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

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Greška", JOptionPane.ERROR_MESSAGE);
    }
	public Rectangle getRectangle() {
		return rectangle;
	}
	
	public void setPoint(Point point) {
		txtX.setText("" + point.getX());
		txtY.setText("" + point.getY());
	}
	
	public void setColors(Color edgeColor, Color innerColor) {
		this.edgeColor = edgeColor;
		this.innerColor = innerColor;
	}
	
	public void setRectangle(Rectangle rect) {
		txtX.setText("" + rect.getUpperLeftPoint().getX());
		txtY.setText("" + rect.getUpperLeftPoint().getY());
		txtHeight.setText("" + rect.getHeight());
		txtWidth.setText("" + rect.getWidth());
		edgeColor = rect.getColor();
		innerColor = rect.getInnerColor();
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

	public JTextField getTxtHeight() {
		return txtHeight;
	}

	public void setTxtHeight(JTextField txtHeight) {
		this.txtHeight = txtHeight;
	}

	public JTextField getTxtWidth() {
		return txtWidth;
	}

	public void setTxtWidth(JTextField txtWidth) {
		this.txtWidth = txtWidth;
	}
}
