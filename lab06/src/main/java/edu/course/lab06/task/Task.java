package edu.course.lab06.task;

public record Task(String id, String title, String category, int estimatedHours, TaskStatus status) {

    public Task(String id, String title, String category, int estimatedHours, TaskStatus status) {
        this.id = requireText(id, "id");
        this.title = requireText(title, "title");
        this.category = requireText(category, "category");

        if (estimatedHours <= 0) throw new IllegalArgumentException("estimatedHours must be greater than zero");
        if (status == null) throw new IllegalArgumentException("status must not be null");


        this.estimatedHours = estimatedHours;
        this.status = status;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(field + " must not be blank");

        return value;
    }
}

