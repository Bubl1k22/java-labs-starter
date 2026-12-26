package edu.course.lab04;

import edu.course.lab04.project.ProjectTask;
import edu.course.lab04.project.StringID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IssueIdTest {
    private ProjectTask projectTask;
    private IssueId issueId;

    @BeforeEach
    void setUp() {
        this.projectTask = new ProjectTask("123", 123);
        this.issueId = new IssueId(projectTask.getId());
    }

    @Test
    void stringify() {
        assertEquals(projectTask.getId() + "." + issueId.getIssueID(), issueId.toString());
    }

    @Test
    void testEquals() {
        IssueId newIssueId =  new IssueId(projectTask.getId());

        assertEquals(issueId, issueId);
        assertNotEquals(newIssueId, issueId);
    }

    @Test
    void testHashCode() {
        IssueId newIssueId =  new IssueId(projectTask.getId());

        assertEquals(issueId.hashCode(), issueId.hashCode());
        assertNotEquals(newIssueId.hashCode(), issueId.hashCode());
    }
}