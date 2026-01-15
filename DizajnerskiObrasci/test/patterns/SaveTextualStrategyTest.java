package patterns;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import patterns.strategy.implementation.SaveTextualStrategy;

class SaveTextualStrategyTest {

    private SaveTextualStrategy strategy;
    private File tempFile;

    @BeforeEach
    void setUp() throws IOException {
        strategy = new SaveTextualStrategy();
        tempFile = File.createTempFile("test", ".txt");
    }

    @AfterEach
    void tearDown() {
        if (tempFile.exists()) {
            tempFile.delete();
        }
    }

    @Test
    void saveShouldWriteTextToFileAndReturnTrue() throws IOException {
        String content = "Hello clean code";

        boolean result = strategy.save(content, tempFile.getAbsolutePath());

        assertTrue(result);

        String fileContent = new String(Files.readAllBytes(tempFile.toPath()));
        assertEquals(content, fileContent);
    }

    @Test
    void saveShouldReturnFalseForInvalidPath() {
        String invalidPath = "/invalid_path/file.txt";

        boolean result = strategy.save("data", invalidPath);

        assertFalse(result);
    }
}
