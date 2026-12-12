package edu.course.lab03;

import java.util.Objects;

public class ProjectTask {
    private final String title;
    private final int effortHours;
    private final TaskStatus status;
    private final int daysUntilDeadline;

    public ProjectTask(String title, int effortHours, TaskStatus status, int daysUntilDeadline) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be blank");
        }
        if (effortHours < 0) {
            throw new IllegalArgumentException("Effort hours must not be negative");
        }
        this.title = title;
        this.effortHours = effortHours;
        this.status = Objects.requireNonNull(status, "Status must not be null");
        this.daysUntilDeadline = daysUntilDeadline;
    }

    public String getTitle() {
        return title;
    }

    public int getEffortHours() {
        return effortHours;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public int getDaysUntilDeadline() {
        return daysUntilDeadline;
    }
}