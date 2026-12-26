package edu.course.lab05;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.CleanupMode;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestTestDir {
    @TempDir(cleanup = CleanupMode.ON_SUCCESS)
    static public Path tempDir;

    @BeforeAll
    static void setTempDir() {
        Path file = tempDir.resolve("numbers.txt");

        try {
            Files.write(file, List.of("10", "bad", "20"), StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @Test
    void testRead() {
        try {
            Files.readAllLines(tempDir.resolve("numbers.txt"));
        } catch (IOException e) {
            fail("Cannot read " + tempDir + ", " + e.getCause());
        }
        assertTrue(true);
    }

    @Test
    void testReadData() {
        int num = 0;
        boolean exception = false;

        try {
            List<String> newList = Files.readAllLines(tempDir.resolve("numbers.txt"), StandardCharsets.UTF_8);

            for (String s : newList) {
                num = Integer.parseInt(s);
            }

        } catch (IOException e) {
            fail("Cannot read " + tempDir + ", " + e.getCause());
        } catch (NumberFormatException e) {
            exception = true;
        }

        assertTrue(exception);
        assertEquals(10, num);
    }



}
