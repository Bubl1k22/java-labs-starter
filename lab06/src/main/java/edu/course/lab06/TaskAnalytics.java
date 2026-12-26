package edu.course.lab06;

import edu.course.lab06.task.Task;
import edu.course.lab06.task.TaskStatus;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class TaskAnalytics {

    private TaskAnalytics() {
    }

    public static Map<TaskStatus, Integer> countByStatus(List<Task> tasks) {
        Map<TaskStatus, Integer> counts = new EnumMap<>(TaskStatus.class);
        for (Task task : tasks) {
            TaskStatus status = task.status();
            Integer current = counts.get(status);

            counts.put(status, current == null ? 1 : current + 1);
        }
        return counts;
    }

    public static Set<String> getUniqueCategories(List<Task> tasks) {
        Set<String> categories = new LinkedHashSet<>();
        for (Task task : tasks) {
            categories.add(task.category());
        }
        return categories;
    }

    public static List<Task> sortByHoursAndId(List<Task> tasks) {
        List<Task> sortedCopy = new ArrayList<>(tasks);

        sortedCopy.sort(Comparator.comparingInt(Task::estimatedHours).thenComparing(Task::id));

        return sortedCopy;
    }
}
