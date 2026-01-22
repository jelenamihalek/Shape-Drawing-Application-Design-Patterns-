package gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class FrmTest extends JFrame {

    private JPanel contentPane;

    private final ButtonGroup colorGroup = new ButtonGroup();
    private DefaultListModel<String> colorListModel = new DefaultListModel<>();

    private JLabel lblCrvena;
    private JLabel lblPlava;
    private JLabel lblZuta;
    private JLabel lblDodatneBoje;

    private JTextField txtDodajBoju;

    public FrmTest() {
        initializeFrame();
        initializeLayout();
    }

    private void initializeFrame() {
        setTitle("Zadatak 1");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 550, 360);

        contentPane = new JPanel(new BorderLayout());
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
    }

    private void initializeLayout() {
        JPanel centerPanel = createCenterPanel();
        JPanel southPanel = createSouthPanel();
        JPanel northPanel = createNorthPanel();

        contentPane.add(centerPanel, BorderLayout.CENTER);
        contentPane.add(southPanel, BorderLayout.SOUTH);
        contentPane.add(northPanel, BorderLayout.NORTH);
    }

    private JPanel createNorthPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.GREEN);
        panel.add(new JLabel("Zadatak 1"));
        return panel;
    }

    private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        lblDodatneBoje = new JLabel("Izaberi dodatne boje:");

        JComboBox<String> cbxDodatneBoje = createExtraColorsComboBox();
        JTextField txtNovaBoja = createAddColorTextField();

        JToggleButton btnCrvena = createColorToggleButton("Crvena", Color.RED);
        JToggleButton btnPlava = createColorToggleButton("Plava", Color.BLUE);
        JToggleButton btnZuta  = createColorToggleButton("Zuta", Color.YELLOW);

        lblCrvena = new JLabel("Crvena");
        lblPlava  = new JLabel("Plava");
        lblZuta   = new JLabel("Zuta");

        JList<String> colorList = new JList<>(colorListModel);

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(lblDodatneBoje, gbc);

        gbc.gridx = 1;
        panel.add(cbxDodatneBoje, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Unesi boju:"), gbc);

        gbc.gridx = 1;
        panel.add(txtNovaBoja, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(btnCrvena, gbc);

        gbc.gridx = 1;
        panel.add(lblCrvena, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(btnPlava, gbc);

        gbc.gridx = 1;
        panel.add(lblPlava, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(btnZuta, gbc);

        gbc.gridx = 1;
        panel.add(lblZuta, gbc);

        gbc.gridx = 2; gbc.gridy = 0; gbc.gridheight = 5;
        panel.add(new JScrollPane(colorList), gbc);

        return panel;
    }

    private JPanel createSouthPanel() {
        JPanel panel = new JPanel(new FlowLayout());

        JButton btnInfo = new JButton("Klikni me");
        btnInfo.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Antistres dugme :)")
        );

        JButton btnDialog = new JButton("Dodaj boju");
        btnDialog.addActionListener(e -> openColorDialog());

        panel.add(btnInfo);
        panel.add(btnDialog);
        return panel;
    }

    private JToggleButton createColorToggleButton(String text, Color color) {
        JToggleButton button = new JToggleButton(text);
        button.setPreferredSize(new Dimension(80, 25));
        colorGroup.add(button);

        button.addActionListener(e -> {
            colorListModel.addElement(text);
            resetLabelColors();
            getLabelByName(text).setForeground(color);
        });

        return button;
    }

    private JComboBox<String> createExtraColorsComboBox() {
        JComboBox<String> combo = new JComboBox<>(new String[]{
                "zelena", "narandzasta", "ljubicasta"
        });

        combo.addActionListener(e -> handleExtraColorSelection(combo));
        return combo;
    }

    private JTextField createAddColorTextField() {
        txtDodajBoju = new JTextField(10);
        txtDodajBoju.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    colorListModel.addElement(txtDodajBoju.getText());
                    txtDodajBoju.setText("");
                }
            }
        });
        return txtDodajBoju;
    }

    private void handleExtraColorSelection(JComboBox<String> combo) {
        String color = combo.getSelectedItem().toString();
        colorListModel.addElement(color);

        if ("zelena".equals(color)) {
            lblDodatneBoje.setForeground(Color.GREEN);
        } else if ("narandzasta".equals(color)) {
            lblDodatneBoje.setForeground(Color.ORANGE);
        } else if ("ljubicasta".equals(color)) {
            lblDodatneBoje.setForeground(Color.MAGENTA);
        } else {
            lblDodatneBoje.setForeground(Color.BLACK);
        }
    }

    private void resetLabelColors() {
        lblCrvena.setForeground(Color.BLACK);
        lblPlava.setForeground(Color.BLACK);
        lblZuta.setForeground(Color.BLACK);
    }

    private JLabel getLabelByName(String name) {
        if ("Crvena".equals(name)) return lblCrvena;
        if ("Plava".equals(name)) return lblPlava;
        return lblZuta;
    }

    private void openColorDialog() {
    	DlgTestBoja dialog = new DlgTestBoja();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        if (!dialog.isOk) {
            return;
        }

        String red   = dialog.txtCrvena.getText();
        String green = dialog.txtZelena.getText();
        String blue  = dialog.txtPlava.getText();

        String colorText = red + " " + green + " " + blue;
        colorListModel.addElement(colorText);

        int r = Integer.parseInt(red);
        int g = Integer.parseInt(green);
        int b = Integer.parseInt(blue);

        contentPane.setBackground(new Color(r, g, b));
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new FrmTest().setVisible(true));
    }
}

