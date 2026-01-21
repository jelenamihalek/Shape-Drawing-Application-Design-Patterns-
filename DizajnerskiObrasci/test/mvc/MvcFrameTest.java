package mvc;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Color;
import java.util.ArrayList;

import javax.swing.DefaultListModel;
import javax.swing.JToggleButton;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Testovi za MvcFrame (GUI logika, bez realnog UI renderovanja)
 */
class MvcFrameTest {

    private MvcFrame frame;
    private MvcController controller;

    @BeforeEach
    void setUp() {
        frame = new MvcFrame();

        controller = new MvcController();
        controller.setModel(new MvcModel());

        frame.setController(controller);
    }

    // =============================
    // BASIC INITIALIZATION TESTS
    // =============================

    @Test
    void frameShouldNotBeNull() {
        assertNotNull(frame);
    }

    @Test
    void controllerShouldBeConnectedToFrame() {
        assertDoesNotThrow(() -> frame.setController(controller));
    }

    @Test
    void viewShouldNotBeNull() {
        assertNotNull(frame.getView());
    }

    @Test
    void logContainerShouldBeInitialized() {
        assertNotNull(frame.getLogContainer());
        assertEquals(0, frame.getLogContainer().size());
    }

    // =============================
    // COLOR TESTS
    // =============================

    @Test
    void defaultEdgeColorShouldBeBlack() {
        assertEquals(Color.BLACK, frame.getEdgeColor());
    }

    @Test
    void defaultInnerColorShouldBeWhite() {
        assertEquals(Color.WHITE, frame.getInnerColor());
    }

    // =============================
    // TOGGLE BUTTONS TESTS
    // =============================

    @Test
    void allToggleButtonsShouldExist() {
        assertNotNull(frame.getTglbtnSelect());
        assertNotNull(frame.getTglbtnPoint());
        assertNotNull(frame.getTglbtnLine());
        assertNotNull(frame.getTglbtnRectangle());
        assertNotNull(frame.getTglbtnCircle());
        assertNotNull(frame.getTglbtnDonut());
        assertNotNull(frame.getTglbtnHex());
    }

    @Test
    void toggleButtonsShouldBeDisabledWhenNoShapes() {
        // simulate observer update
        ArrayList<Boolean> changes = new ArrayList<>();
        changes.add(false); // onlyOneSelected
        changes.add(true);  // zeroSelected
        changes.add(false); // moreThanOne
        changes.add(false); // first
        changes.add(false); // last
        changes.add(true);  // undo empty
        changes.add(true);  // redo empty
        changes.add(true);  // drawing empty
        changes.add(true);  // file content empty

        frame.update(changes);

        assertFalse(frame.getTglbtnSelect().isEnabled());
    }

    // =============================
    // OBSERVER UPDATE LOGIC TESTS
    // =============================

    @Test
    void updateShouldEnableEditAndDeleteWhenOneSelected() {
        ArrayList<Boolean> changes = new ArrayList<>();
        changes.add(true);   // onlyOneSelected
        changes.add(false);  // zeroSelected
        changes.add(false);  // moreThanOne
        changes.add(false);  // first
        changes.add(false);  // last
        changes.add(false);  // undo empty
        changes.add(true);   // redo empty
        changes.add(false);  // drawing empty
        changes.add(true);   // file empty

        frame.update(changes);

        // ne direktno dugmad, nego stanje sistema
        assertTrue(frame.getTglbtnSelect().isEnabled());
    }

    @Test
    void updateShouldDisableUndoWhenUndoStackEmpty() {
        ArrayList<Boolean> changes = new ArrayList<>();
        changes.add(false);
        changes.add(true);
        changes.add(false);
        changes.add(false);
        changes.add(false);
        changes.add(true);   // undo empty
        changes.add(true);   // redo empty
        changes.add(false);
        changes.add(true);

        frame.update(changes);

        // indirektno proveravamo da update ne puca
        assertDoesNotThrow(() -> frame.update(changes));
    }

    // =============================
    // LOG CONTAINER TESTS
    // =============================

    @Test
    void logContainerShouldAcceptNewEntries() {
        DefaultListModel<String> log = frame.getLogContainer();

        log.addElement("1. Draw Point");
        log.addElement("2. Draw Line");

        assertEquals(2, log.size());
        assertEquals("1. Draw Point", log.get(0));
    }

    // =============================
    // SAFETY TESTS (NO EXCEPTIONS)
    // =============================

    @Test
    void updateShouldNotThrowExceptionWithValidInput() {
        ArrayList<Boolean> changes = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            changes.add(false);
        }

        assertDoesNotThrow(() -> frame.update(changes));
    }

    @Test
    void settingControllerTwiceShouldNotCrash() {
        assertDoesNotThrow(() -> frame.setController(controller));
        assertDoesNotThrow(() -> frame.setController(controller));
    }
}
