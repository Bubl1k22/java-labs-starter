package edu.course.lab05.task;

import edu.course.lab05.DataLoadingException;
import edu.course.lab05.LoadResult;
import edu.course.lab05.ValidationError;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class TaskFileLoader {
    private static final String HEADER = "id;title;category;estimatedHours;status";

    public LoadResult load(Path path) {
        final List<String> lines;

        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException | SecurityException exception) {
            throw new DataLoadingException("Cannot read " + path, exception);
        }

        if (lines.isEmpty() || !HEADER.equals(lines.getFirst().trim())) {
            IllegalArgumentException cause = new IllegalArgumentException("Expected header: " + HEADER);
            throw new DataLoadingException("Invalid file header in " + path, cause);
        }

        List<Task> tasks = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank()) {
                continue;
            }

            parseLine(line, i + 1, tasks, errors);
        }

        return new LoadResult(tasks, errors);
    }

    private void parseLine(String line, int lineNumber, List<Task> tasks, List<ValidationError> errors) {
        String[] fields = line.split(";", -1);

        if (fields.length != 5) {
            errors.add(new ValidationError(lineNumber, "row", "Expected 5 fields, but found " + fields.length));
            return;
        }

        String[] fieldNames = {"id", "title", "category", "estimatedHours", "status"};
        for (int i = 0; i < fields.length; i++) {
            fields[i] = fields[i].trim();
            if (fields[i].isEmpty()) errors.add(new ValidationError(lineNumber, fieldNames[i], "Field must not be empty"));
        }
        
        for (ValidationError error : errors) {
            if (error.lineNumber() == lineNumber) return;
        }

        int estimatedHours;

        try {
            estimatedHours = Integer.parseInt(fields[3]);
        } catch (NumberFormatException exception) {
            errors.add(new ValidationError(lineNumber, "estimatedHours", "Field must be an integer"));
            return;
        }

        if (estimatedHours <= 0) {
            errors.add(new ValidationError(lineNumber, "estimatedHours", "Value must be greater than zero"));
            return;
        }

        final TaskStatus status;
        try {
            status = TaskStatus.valueOf(fields[4]);
        } catch (IllegalArgumentException exception) {
            errors.add(new ValidationError(lineNumber, "status", "Unknown status: " + fields[4]));
            return;
        }

        tasks.add(new Task(fields[0], fields[1], fields[2], estimatedHours, status));
    }
}
