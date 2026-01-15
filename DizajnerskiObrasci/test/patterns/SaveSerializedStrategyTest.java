package patterns;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import geometry.Point;
import geometry.Shape;
import patterns.strategy.DataSaver;
import patterns.strategy.implementation.SaveSerializedStrategy;

class SaveSerializedStrategyTest {

    private static final String FILE_NAME = "test_shapes.ser";

    @AfterEach
    void cleanup() {
        new File(FILE_NAME).delete();
    }

    @Test
    void shouldSerializeAndDeserializeShapes() throws Exception {
        // arrange
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Point(10, 10));
        shapes.add(new Point(20, 20));

        DataSaver saver = new DataSaver();
        saver.setStrategy(new SaveSerializedStrategy());

        // act
        boolean result = saver.saveData(shapes, FILE_NAME);

        // assert
        assertTrue(result);

        FileInputStream fis = new FileInputStream(FILE_NAME);
        ObjectInputStream ois = new ObjectInputStream(fis);

        Object readObject = ois.readObject();

        ois.close();
        fis.close();

        assertNotNull(readObject);
        assertTrue(readObject instanceof ArrayList);
        assertEquals(2, ((ArrayList<?>) readObject).size());
    }
}