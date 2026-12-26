package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PriorityPolicyTest {

    @Test
    void effortPolicyPrefersHigherEffortAndDoesNotMutateTask() {
        ProjectTask smallTask = new ProjectTask("Docs", 2, TaskStatus.BACKLOG, 10);
        ProjectTask bigTask = new ProjectTask("Core API", 16, TaskStatus.BACKLOG, 10);
        PriorityPolicy policy = new EffortPriorityPolicy();

        assertTrue(policy.calculatePriority(bigTask) > policy.calculatePriority(smallTask));
        assertEquals("Docs", smallTask.getTitle());
        assertEquals(2, smallTask.getEffortHours());
    }

    @Test
    void effortPolicyReturnsEqualScoreForEqualEffort() {
        ProjectTask first = new ProjectTask("A", 5, TaskStatus.BACKLOG, 5);
        ProjectTask second = new ProjectTask("B", 5, TaskStatus.BLOCKED, 1);
        PriorityPolicy policy = new EffortPriorityPolicy();

        assertEquals(policy.calculatePriority(first), policy.calculatePriority(second));
    }

    @Test
    void statusPolicyRanksBlockedHigherThanReview() {
        ProjectTask blocked = new ProjectTask("DB lock", 4, TaskStatus.BLOCKED, 7);
        ProjectTask review = new ProjectTask("PR review", 4, TaskStatus.REVIEW, 7);
        PriorityPolicy policy = new StatusPriorityPolicy();

        assertTrue(policy.calculatePriority(blocked) > policy.calculatePriority(review));
    }

    @Test
    void statusPolicyRanksActiveTaskHigherThanDone() {
        ProjectTask active = new ProjectTask("Feature", 6, TaskStatus.IN_PROGRESS, 4);
        ProjectTask done = new ProjectTask("Old chore", 10, TaskStatus.DONE, 1);
        PriorityPolicy policy = new StatusPriorityPolicy();

        assertTrue(policy.calculatePriority(active) > policy.calculatePriority(done));
    }

    @Test
    void prioritizerSwitchesPolicyWithoutChangingPrioritizer() {
        ProjectTask highEffortBacklog = new ProjectTask("Refactor", 20, TaskStatus.BACKLOG, 14);
        ProjectTask urgentBlocked = new ProjectTask("Hotfix", 2, TaskStatus.BLOCKED, 1);

        TaskPrioritizer prioritizer = new TaskPrioritizer(new EffortPriorityPolicy());
        assertSame(highEffortBacklog, prioritizer.chooseHigherPriority(highEffortBacklog, urgentBlocked));

        prioritizer.setPolicy(new StatusPriorityPolicy());
        assertSame(urgentBlocked, prioritizer.chooseHigherPriority(highEffortBacklog, urgentBlocked));
    }
    
    @Test
    void deadlinePolicyPrefersCloserDeadline() {
        ProjectTask urgent = new ProjectTask("Hotfix", 2, TaskStatus.BACKLOG, 1);
        ProjectTask later = new ProjectTask("Refactoring", 15, TaskStatus.BLOCKED, 14);
        PriorityPolicy policy = new DeadlinePriorityPolicy();

        assertTrue(policy.calculatePriority(urgent) > policy.calculatePriority(later));
    }

    @Test
    void deadlinePolicyHandlesOverdueTask() {
        ProjectTask overdue = new ProjectTask("Late task", 3, TaskStatus.REVIEW, -2);
        ProjectTask upcoming = new ProjectTask("Next week task", 3, TaskStatus.IN_PROGRESS, 7);
        PriorityPolicy policy = new DeadlinePriorityPolicy();

        assertTrue(policy.calculatePriority(overdue) > policy.calculatePriority(upcoming));
    }
}