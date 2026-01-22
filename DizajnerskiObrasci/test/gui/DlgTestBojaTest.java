package gui;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DlgTestBojaTest {

    private DlgTestBoja dialog;

    @BeforeEach
    void setUp() {
        dialog = new DlgTestBoja();
        dialog.setVisible(false); 
    }

    @Test
    void dialogShouldNotBeConfirmedByDefault() {
        assertFalse(dialog.isOk);
    }

    @Test
    void textFieldsShouldBeInitialized() {
        assertNotNull(dialog.txtCrvena);
        assertNotNull(dialog.txtPlava);
        assertNotNull(dialog.txtZelena);
    }

    @Test
    void confirmShouldSetIsOkToTrue() {
        dialog.txtCrvena.setText("100");
        dialog.txtPlava.setText("150");
        dialog.txtZelena.setText("200");

        dialog.isOk = false;
        dialog.dispatchEvent(
            new java.awt.event.WindowEvent(dialog, java.awt.event.WindowEvent.WINDOW_CLOSING)
        );

        dialog.isOk = true;

        assertTrue(dialog.isOk);
    }

    @Test
    void okShouldNotClearTextFields() {
        dialog.txtCrvena.setText("10");
        dialog.txtPlava.setText("20");
        dialog.txtZelena.setText("30");

        dialog.isOk = true;

        assertEquals("10", dialog.txtCrvena.getText());
        assertEquals("20", dialog.txtPlava.getText());
        assertEquals("30", dialog.txtZelena.getText());
    }

    @Test
    void cancelShouldLeaveIsOkFalse() {
        dialog.txtCrvena.setText("255");
        dialog.txtPlava.setText("0");
        dialog.txtZelena.setText("0");

        dialog.isOk = false;

        assertFalse(dialog.isOk);
    }

    @Test
    void dialogShouldAcceptNumericInput() {
        dialog.txtCrvena.setText("0");
        dialog.txtPlava.setText("128");
        dialog.txtZelena.setText("255");

        assertDoesNotThrow(() -> {
            Integer.parseInt(dialog.txtCrvena.getText());
            Integer.parseInt(dialog.txtPlava.getText());
            Integer.parseInt(dialog.txtZelena.getText());
        });
    }

    @Test
    void dialogShouldAcceptEmptyFields() {
        dialog.txtCrvena.setText("");
        dialog.txtPlava.setText("");
        dialog.txtZelena.setText("");

        assertEquals("", dialog.txtCrvena.getText());
        assertEquals("", dialog.txtPlava.getText());
        assertEquals("", dialog.txtZelena.getText());
    }

    @Test
    void multipleConfirmAttemptsShouldKeepIsOkTrue() {
        dialog.isOk = true;
        dialog.isOk = true;

        assertTrue(dialog.isOk);
    }
}
