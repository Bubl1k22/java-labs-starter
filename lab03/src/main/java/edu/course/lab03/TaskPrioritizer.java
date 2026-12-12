package edu.course.lab03;

import java.util.Objects;

public class TaskPrioritizer {
    private PriorityPolicy policy;

    public TaskPrioritizer(PriorityPolicy policy) {
        this.policy = Objects.requireNonNull(policy, "PriorityPolicy must not be null");
    }

    public void setPolicy(PriorityPolicy policy) {
        this.policy = Objects.requireNonNull(policy, "PriorityPolicy must not be null");
    }

    public ProjectTask chooseHigherPriority(ProjectTask first, ProjectTask second) {
        Objects.requireNonNull(first, "First task must not be null");
        Objects.requireNonNull(second, "Second task must not be null");

        int firstScore = policy.calculatePriority(first);
        int secondScore = policy.calculatePriority(second);

        return firstScore >= secondScore ? first : second;
    }
}