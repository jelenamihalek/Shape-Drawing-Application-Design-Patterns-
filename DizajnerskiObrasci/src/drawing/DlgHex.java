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

import geometry.Point;
import patterns.adapter.HexagonAdapter;

public class DlgHex extends JDialog {

    private JTextField txtX;
    private JTextField txtY;
    private JTextField txtRadius;

    private HexagonAdapter hexagon;
    private Color edgeColor;
    private Color innerColor;

    private JButton btnInnerColor;
    private JButton btnEdgeColor;

    public DlgHex() {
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
        setBounds(100, 100, 300, 200);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    private void initializeComponents() {
        txtX = new JTextField(10);
        txtY = new JTextField(10);
        txtRadius = new JTextField(10);

        btnInnerColor = new JButton("Inner color");
        btnEdgeColor = new JButton("Edge color");
    }

    private void layoutComponents() {
        JPanel pnlCenter = new JPanel();
        add(pnlCenter, BorderLayout.CENTER);

        JLabel lblX = new JLabel("X koordinata", SwingConstants.CENTER);
        JLabel lblY = new JLabel("Y koordinata", SwingConstants.CENTER);
        JLabel lblRadius = new JLabel("Radius", SwingConstants.CENTER);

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
        add(pnlSouth, BorderLayout.SOUTH);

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

    private void onConfirm() {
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

            hexagon = new HexagonAdapter();
            hexagon.moveTo(x, y);
            hexagon.setR(radius);
            hexagon.setColor(edgeColor);
            hexagon.setInnerColor(innerColor);

            dispose();

        } catch (NumberFormatException ex) {
            showError("Unesite ispravne numeričke vrednosti!");
        }
    }

    boolean isInputValid(int x, int y, int radius) {
        return x >= 0 && y >= 0 && radius > 0;
    }

    void confirmForTest() {
        onConfirm();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Greška",
                JOptionPane.ERROR_MESSAGE
        );
    }
    

    public HexagonAdapter getHexagon() {
        return hexagon;
    }

    public void setPoint(Point point) {
        txtX.setText(String.valueOf(point.getX()));
        txtY.setText(String.valueOf(point.getY()));
    }

    public void setColors(Color edgeColor, Color innerColor) {
        this.edgeColor = edgeColor;
        this.innerColor = innerColor;
    }

    public void setHexagon(HexagonAdapter hexagon) {
        txtX.setText(String.valueOf(hexagon.getX()));
        txtY.setText(String.valueOf(hexagon.getY()));
        txtRadius.setText(String.valueOf(hexagon.getR()));

        edgeColor = hexagon.getColor();
        innerColor = hexagon.getInnerColor();
    }

    public JTextField getTxtX() { return txtX; }
    
    public JTextField getTxtY() { return txtY; }
    
    public JTextField getTxtRadius() { return txtRadius; }
}


