package edu.course.lab05;

import edu.course.lab05.task.Task;
import edu.course.lab05.task.TaskFileLoader;
import edu.course.lab05.task.TaskStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskFileLoaderTest {
    @TempDir
    Path tempDir;

    private final TaskFileLoader loader = new TaskFileLoader();

    private Path createFile(String... lines) throws IOException {
        Path file = tempDir.resolve("tasks-" + System.nanoTime() + ".txt");
        Files.write(file, List.of(lines), StandardCharsets.UTF_8);
        return file;
    }

    @Test
    void loadsCorrectFile() throws IOException {
        Path file = createFile(
                "id;title;category;estimatedHours;status",
                "T-101;Prepare release;backend;8;READY"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.tasks().size());
        assertTrue(result.errors().isEmpty());
        Task task = result.tasks().getFirst();
        assertEquals("T-101", task.id());
        assertEquals("Prepare release", task.title());
        assertEquals("backend", task.category());
        assertEquals(8, task.estimatedHours());
        assertEquals(TaskStatus.READY, task.status());
    }

    @Test
    void supportsUnicodeText() throws IOException {
        Path file = createFile(
                "id;title;category;estimatedHours;status",
                "T-102;Разработка интерфейса;клиентская часть;12;IN_PROGRESS"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.tasks().size());
        assertEquals("Разработка интерфейса", result.tasks().getFirst().title());
        assertEquals("клиентская часть", result.tasks().getFirst().category());
    }

    @Test
    void reportsEmptyField() throws IOException {
        Path file = createFile(
                "id;title;category;estimatedHours;status",
                "T-103;;backend;4;READY"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.tasks().isEmpty());
        assertEquals(1, result.errors().size());
        assertEquals(2, result.errors().getFirst().lineNumber());
        assertEquals("title", result.errors().getFirst().field());
    }

    @Test
    void reportsInvalidNumber() throws IOException {
        Path file = createFile(
                "id;title;category;estimatedHours;status",
                "T-104;Write tests;backend;many;READY"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.tasks().isEmpty());
        assertEquals("estimatedHours", result.errors().getFirst().field());
    }

    @Test
    void reportsUnknownStatus() throws IOException {
        Path file = createFile(
                "id;title;category;estimatedHours;status",
                "T-105;Deploy;backend;3;WAITING"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.tasks().isEmpty());
        assertEquals("status", result.errors().getFirst().field());
    }

    @Test
    void reportsWrongColumnCount() throws IOException {
        Path file = createFile(
                "id;title;category;estimatedHours;status",
                "T-106;Deploy;backend;3"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.tasks().isEmpty());
        assertEquals("row", result.errors().getFirst().field());
        assertTrue(result.errors().getFirst().message().contains("Expected 5 fields"));
    }

    @Test
    void loadsValidRowsAndCollectsInvalidRowsTogether() throws IOException {
        Path file = createFile(
                "id;title;category;estimatedHours;status",
                "T-107;First task;backend;5;READY",
                "T-108;Broken task;backend;abc;READY",
                "T-109;Третья задача;frontend;7;DONE"
        );

        LoadResult result = loader.load(file);

        assertEquals(2, result.tasks().size());
        assertEquals(1, result.errors().size());
        assertEquals("T-107", result.tasks().getFirst().id());
        assertEquals("T-109", result.tasks().get(1).id());
        assertEquals(3, result.errors().getFirst().lineNumber());
    }

    @Test
    void missingFileThrowsDataLoadingExceptionAndPreservesCause() {
        Path missingFile = tempDir.resolve("missing.txt");

        DataLoadingException exception = assertThrows(
                DataLoadingException.class,
                () -> loader.load(missingFile)
        );

        assertNotNull(exception.getCause());
        assertInstanceOf(IOException.class, exception.getCause());
    }

    @Test
    void invalidHeaderIsRejectedSeparately() throws IOException {
        Path file = createFile(
                "id;name;category;estimatedHours;status",
                "T-110;Task;backend;2;READY"
        );

        assertThrows(DataLoadingException.class, () -> loader.load(file));
    }
}
