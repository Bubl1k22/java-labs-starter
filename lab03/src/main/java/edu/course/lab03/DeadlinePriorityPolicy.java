package edu.course.lab03;

import java.util.Objects;

public class DeadlinePriorityPolicy implements PriorityPolicy {

    @Override
    public int calculatePriority(ProjectTask task) {
        Objects.requireNonNull(task, "Task must not be null");
        return 100 - task.getDaysUntilDeadline();
    }
}