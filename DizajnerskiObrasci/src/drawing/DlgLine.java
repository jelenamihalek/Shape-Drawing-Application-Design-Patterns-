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

import geometry.Line;
import geometry.Point;

public class DlgLine extends JDialog {

    private JTextField txtX1;
    private JTextField txtY1;
    private JTextField txtX2;
    private JTextField txtY2;

    private Line line;
    private Color edgeColor = Color.BLACK;

    private JLabel lblX1;
    private JLabel lblY1;
    private JLabel lblX2;
    private JLabel lblY2;

    private JButton btnColor;

    public DlgLine() {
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
        lblX1 = new JLabel("1. X koordinata", SwingConstants.CENTER);
        lblY1 = new JLabel("1. Y koordinata", SwingConstants.CENTER);
        lblX2 = new JLabel("2. X koordinata", SwingConstants.CENTER);
        lblY2 = new JLabel("2. Y koordinata", SwingConstants.CENTER);

        txtX1 = new JTextField(10);
        txtY1 = new JTextField(10);
        txtX2 = new JTextField(10);
        txtY2 = new JTextField(10);

        btnColor = new JButton("Edge color");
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
                        .addComponent(lblX1, 140, 140, 140)
                        .addComponent(lblY1, 140, 140, 140)
                        .addComponent(lblX2, 140, 140, 140)
                        .addComponent(lblY2, 140, 140, 140))
                    .addGroup(layout.createParallelGroup(Alignment.LEADING)
                        .addComponent(txtX1)
                        .addComponent(txtY1)
                        .addComponent(txtX2)
                        .addComponent(txtY2)))
                .addGroup(layout.createSequentialGroup()
                    .addGap(75)
                    .addComponent(btnColor, 150, 150, 150))
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(lblX1)
                    .addComponent(txtX1))
                .addGroup(layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(lblY1)
                    .addComponent(txtY1))
                .addGroup(layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(lblX2)
                    .addComponent(txtX2))
                .addGroup(layout.createParallelGroup(Alignment.BASELINE)
                    .addComponent(lblY2)
                    .addComponent(txtY2))
                .addPreferredGap(ComponentPlacement.UNRELATED)
                .addComponent(btnColor)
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
        btnColor.addActionListener(e -> chooseEdgeColor());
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
            int x1 = Integer.parseInt(txtX1.getText());
            int y1 = Integer.parseInt(txtY1.getText());
            int x2 = Integer.parseInt(txtX2.getText());
            int y2 = Integer.parseInt(txtY2.getText());

            if (!isInputValid(x1, y1, x2, y2)) {
                showError("Uneli ste pogrešne podatke!");
                return;
            }

            line = new Line(
                    new Point(x1, y1),
                    new Point(x2, y2),
                    false,
                    edgeColor
            );

            dispose();

        } catch (NumberFormatException ex) {
            showError("Unesite ispravne numeričke vrednosti!");
        }
    }

    private boolean isInputValid(int x1, int y1, int x2, int y2) {
        return x1 >= 0 && y1 >= 0 && x2 >= 0 && y2 >= 0;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Greška",
                JOptionPane.ERROR_MESSAGE
        );
    }


    public Line getLine() {
        return line;
    }

	public void setLine(Line line) {
		txtX1.setText("" + line.getStartPoint().getX());
		txtY1.setText("" + line.getStartPoint().getY());
		txtX2.setText("" + line.getEndPoint().getX());
		txtY2.setText("" + line.getEndPoint().getY());
		edgeColor = line.getColor();
	}

	public JTextField getTxtFirstX() {
		return txtX1;
	}

	public void setTxtFirstX(JTextField txtFirstX) {
		this.txtX1 = txtFirstX;
	}

	public JTextField getTxtFirstY() {
		return txtY1;
	}

	public void setTxtFirstY(JTextField txtFirstY) {
		this.txtY1 = txtFirstY;
	}

	public JTextField getTxtSecondX() {
		return txtX2;
	}

	public void setTxtSecondX(JTextField txtSecondX) {
		this.txtX2 = txtSecondX;
	}

	public JTextField getTxtSecondY() {
		return txtY2;
	}
	
	public void setTxtSecondY(JTextField txtSecondY) {
		this.txtY2 = txtSecondY;
	}
}
