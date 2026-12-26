package edu.course.lab05;

import edu.course.lab05.task.Task;

import java.util.List;

public record LoadResult(List<Task> tasks, List<ValidationError> errors) {

    public LoadResult(List<Task> tasks, List<ValidationError> errors) {
        this.tasks = List.copyOf(tasks);
        this.errors = List.copyOf(errors);
    }
}
