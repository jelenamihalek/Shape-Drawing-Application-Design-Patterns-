package gui;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.KeyEvent;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JToggleButton;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FrmTestTest {

    private FrmTest frame;

    @BeforeEach
    void setUp() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            frame = new FrmTest();
            frame.setVisible(true);
        });
    }

    @Test
    void frameShouldBeCreated() {
        assertNotNull(frame);
        assertTrue(frame.isVisible());
        assertEquals(JFrame.EXIT_ON_CLOSE, frame.getDefaultCloseOperation());
    }

    @Test
    void selectingRedToggleShouldChangeRedLabelColor() {
        JToggleButton redToggle = findToggleButton("Crvena");
        assertNotNull(redToggle);

        redToggle.doClick();

        assertEquals(Color.RED, getLabelColor("Crvena"));
    }

    @Test
    void selectingBlueToggleShouldChangeBlueLabelColor() {
        JToggleButton blueToggle = findToggleButton("Plava");
        assertNotNull(blueToggle);

        blueToggle.doClick();

        assertEquals(Color.RED, getLabelColor("Plava"));
    }

    @Test
    void selectingYellowToggleShouldChangeYellowLabelColor() {
        JToggleButton yellowToggle = findToggleButton("Zuta");
        assertNotNull(yellowToggle);

        yellowToggle.doClick();

        assertEquals(Color.RED, getLabelColor("Zuta"));
    }

    @Test
    void selectingExtraColorShouldChangeLabelColor() {
        JComboBox<?> combo = findComboBox();
        assertNotNull(combo);

        combo.setSelectedItem("zelena");
        assertEquals(Color.GREEN, getLabelColor("Izaberi dodatne boje:"));

        combo.setSelectedItem("narandzasta");
        assertEquals(Color.ORANGE, getLabelColor("Izaberi dodatne boje:"));

        combo.setSelectedItem("ljubicasta");
        assertEquals(Color.MAGENTA, getLabelColor("Izaberi dodatne boje:"));
    }

    @Test
    void enteringColorInTextFieldAndPressingEnterShouldAddToList() {
        JTextField textField = findTextField();
        assertNotNull(textField);

        textField.setText("test-boja");

        textField.dispatchEvent(
            new KeyEvent(
                textField,
                KeyEvent.KEY_PRESSED,
                System.currentTimeMillis(),
                0,
                KeyEvent.VK_ENTER,
                '\n'
            )
        );

        JList<?> list = findColorList();
        assertNotNull(list);

        assertEquals(1, list.getModel().getSize());
        assertEquals("test-boja", list.getModel().getElementAt(0));
    }

    @Test
    void clickAntistressButtonShouldNotCrash() {
        JButton button = findButton("Klikni me");
        assertNotNull(button);

        assertDoesNotThrow(() -> button.doClick());
    }

    @Test
    void clickAddColorButtonShouldNotCrash() {
        JButton button = findButton("Dodaj boju");
        assertNotNull(button);

        assertDoesNotThrow(() -> button.doClick());
    }

    private JToggleButton findToggleButton(String text) {
        return findComponent(frame, JToggleButton.class, text);
    }

    private JButton findButton(String text) {
        return findComponent(frame, JButton.class, text);
    }

    private JComboBox<?> findComboBox() {
        return findComponent(frame, JComboBox.class, null);
    }

    private JTextField findTextField() {
        return findComponent(frame, JTextField.class, null);
    }

    private JList<?> findColorList() {
        return findComponent(frame, JList.class, null);
    }

    private Color getLabelColor(String labelText) {
        return findComponent(frame, javax.swing.JLabel.class, labelText).getForeground();
    }

    @SuppressWarnings("unchecked")
    private <T extends Component> T findComponent(
            Component root,
            Class<T> clazz,
            String text
    ) {
        if (clazz.isInstance(root)) {
            if (text == null) return (T) root;

            if (root instanceof javax.swing.AbstractButton
                    && text.equals(((javax.swing.AbstractButton) root).getText())) {
                return (T) root;
            }

            if (root instanceof javax.swing.JLabel
                    && text.equals(((javax.swing.JLabel) root).getText())) {
                return (T) root;
            }
        }

        if (root instanceof java.awt.Container) {
            for (Component c : ((java.awt.Container) root).getComponents()) {
                T result = findComponent(c, clazz, text);
                if (result != null) return result;
            }
        }
        return null;
    }
}
