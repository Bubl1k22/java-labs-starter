package edu.course.lab03;

import java.util.Objects;

public class StatusPriorityPolicy implements PriorityPolicy {

    @Override
    public int calculatePriority(ProjectTask task) {
        Objects.requireNonNull(task, "Task must not be null");
        return switch (task.getStatus()) {
            case BLOCKED -> 40;
            case IN_PROGRESS -> 30;
            case REVIEW -> 20;
            case BACKLOG -> 10;
            case DONE -> 0;
        };
    }
}