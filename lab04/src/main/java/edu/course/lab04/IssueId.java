package edu.course.lab04;

import edu.course.lab04.project.ProjectTask;
import edu.course.lab04.project.StringID;

import java.util.Objects;

public final class IssueId {
    private final StringID PROJECT_ID;
    private final StringID ISSUE_ID;

    public IssueId(StringID PROJECT_ID) {
        this.PROJECT_ID = PROJECT_ID;
        this.ISSUE_ID = new StringID();
    }

    public StringID getProjectID() {
        return PROJECT_ID;
    }

    public StringID getIssueID() {
        return ISSUE_ID;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        IssueId issueId = (IssueId) o;
        return PROJECT_ID.equals(issueId.PROJECT_ID) && ISSUE_ID.equals(issueId.ISSUE_ID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(PROJECT_ID.hashCode(), ISSUE_ID.hashCode());
    }

    @Override
    public String toString() {
        return PROJECT_ID.toString() + "." + ISSUE_ID.toString();
    }
}
