package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class DlgTestBoja extends JDialog {

    private JPanel contentPanel;

    protected JTextField txtCrvena;
    protected JTextField txtPlava;
    protected JTextField txtZelena;

    protected boolean isOk = false;

    public DlgTestBoja() {
        setupDialog();
        initLayout();
        initFields();
        initButtons();
    }

    private void setupDialog() {
        setTitle("RGB boje");
        setModal(true);
        setBounds(100, 100, 450, 300);
        setLayout(new BorderLayout());
    }

    private void initLayout() {
        contentPanel = new JPanel();
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPanel.setLayout(createGridLayout());
        add(contentPanel, BorderLayout.CENTER);
    }

    private GridBagLayout createGridLayout() {
        GridBagLayout layout = new GridBagLayout();
        layout.columnWidths = new int[] { 0, 0, 0 };
        layout.rowHeights = new int[] { 0, 0, 0, 0, 0 };
        layout.columnWeights = new double[] { 0.0, 1.0, Double.MIN_VALUE };
        layout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
        return layout;
    }

    private void initFields() {
        addLabel("Vrednost crvene:", 1);
        txtCrvena = addTextField(1);

        addLabel("Vrednost plave:", 2);
        txtPlava = addTextField(2);

        addLabel("Vrednost zelene:", 3);
        txtZelena = addTextField(3);
    }

    private void initButtons() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton okButton = createOkButton();
        JButton cancelButton = createCancelButton();

        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        getRootPane().setDefaultButton(okButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JButton createOkButton() {
        JButton button = new JButton("OK");
        button.addActionListener(e -> onConfirm());
        return button;
    }

    private JButton createCancelButton() {
        JButton button = new JButton("Cancel");
        button.addActionListener(e -> onCancel());
        return button;
    }

    private void onConfirm() {
        isOk = true;
        setVisible(false);
    }

    private void onCancel() {
        setVisible(false);
    }

    private void addLabel(String text, int row) {
        JLabel label = new JLabel(text);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 5, 5);
        gbc.anchor = GridBagConstraints.EAST;
        gbc.gridx = 0;
        gbc.gridy = row;

        contentPanel.add(label, gbc);
    }

    private JTextField addTextField(int row) {
        JTextField field = new JTextField(10);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 5, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 1;
        gbc.gridy = row;

        contentPanel.add(field, gbc);
        return field;
    }
}
