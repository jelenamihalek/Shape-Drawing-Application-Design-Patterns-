package mvc;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class MvcViewTest {

    private MvcView view;
    private MvcModel model;

    @BeforeEach
    void setUp() {
        view = new MvcView();
        model = new MvcModel();
        view.setModel(model);
    }

    @Test
    void paintShouldNotThrowExceptionWhenModelIsEmpty() {
        Graphics g = new BufferedImage(
                100,
                100,
                BufferedImage.TYPE_INT_RGB
        ).getGraphics();

        assertDoesNotThrow(() -> view.paint(g));
    }
}
