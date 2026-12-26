package edu.course.lab04;

import edu.course.lab04.project.ProjectTask;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IssueRegistryTest {

    private IssueRegistry issueRegistry;
    private ProjectTask projectTask;
    private IssueId issueId;

    @BeforeEach
    void setUp() {
        issueRegistry = new IssueRegistry();
        projectTask = new ProjectTask("123", 123);

        issueId = issueRegistry.addIssue(projectTask);
    }

    @Test
    void addIssue() {
        assertEquals(issueRegistry.getIssue(issueId), projectTask);
    }

    @Test
    void removeIssue() {
        issueRegistry.removeIssue(issueId);

        assertNull(issueRegistry.getIssue(issueId));
    }

    @Test
    void getIssue() {
        assertEquals(projectTask, issueRegistry.getIssue(issueId));
    }

    @Test
    void updateIssue() {
        ProjectTask newProjectTask = new ProjectTask("321", 321);

        issueRegistry.updateIssue(issueId, newProjectTask);

        assertEquals(newProjectTask, issueRegistry.getIssue(issueId));
    }

    @Test
    void isExist() {
        assertTrue(issueRegistry.isExist(issueId));
    }

    @Test
    void size() {
        assertEquals(1, issueRegistry.size());
    }
}