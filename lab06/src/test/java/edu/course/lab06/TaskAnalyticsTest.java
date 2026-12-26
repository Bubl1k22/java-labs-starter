package edu.course.lab06;

import edu.course.lab06.task.Task;
import edu.course.lab06.task.TaskStatus;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class TaskAnalyticsTest {

    private final List<Task> sampleTasks = List.of(
            new Task("T-103", "a1", "aaaa", 4, TaskStatus.DONE),
            new Task("T-101", "b1", "bbbb", 8, TaskStatus.IN_PROGRESS),
            new Task("T-102", "c1", "bbbb", 4, TaskStatus.TODO),
            new Task("T-104", "d1", "cccc", 6, TaskStatus.TODO)
    );

    @Test
    void testCountByStatus() {
        Map<TaskStatus, Integer> counts = TaskAnalytics.countByStatus(sampleTasks);
        assertEquals(2, counts.get(TaskStatus.TODO));
        assertEquals(1, counts.get(TaskStatus.IN_PROGRESS));
        assertEquals(1, counts.get(TaskStatus.DONE));
    }

    @Test
    void testUniqueCategories() {
        Set<String> categories = TaskAnalytics.getUniqueCategories(sampleTasks);
        assertEquals(Set.of("aaaa", "bbbb", "cccc"), categories);
        assertEquals(3, categories.size());
    }

    @Test
    void testSortByHoursAndIdWithoutMutatingOriginal() {
        List<Task> sorted = TaskAnalytics.sortByHoursAndId(sampleTasks);

        assertEquals(List.of("T-102", "T-103", "T-104", "T-101"),
                List.of(sorted.get(0).id(), sorted.get(1).id(), sorted.get(2).id(), sorted.get(3).id()));

        assertEquals("T-103", sampleTasks.getFirst().id());
    }

    @Test
    void testTaskValidation() {
        assertThrows(IllegalArgumentException.class,
                () -> new Task(" ", "Title", "Cat", 5, TaskStatus.TODO));

        assertThrows(IllegalArgumentException.class,
                () -> new Task("T-101", "Title", "Cat", 0, TaskStatus.TODO));

        assertThrows(IllegalArgumentException.class,
                () -> new Task("T-101", "Title", "Cat", 5, null));
    }
}
