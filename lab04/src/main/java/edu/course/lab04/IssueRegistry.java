package edu.course.lab04;

import edu.course.lab04.project.ProjectTask;
import edu.course.lab04.project.StringID;

import java.util.HashMap;

public class IssueRegistry {
    private HashMap<IssueId, ProjectTask> issues;

    public IssueRegistry() {
        issues = new HashMap<>();
    }

    public IssueRegistry(HashMap<IssueId, ProjectTask> issues) {
        this.issues = issues;
    }

    public IssueId addIssue(ProjectTask projectTask) {
        IssueId id = new IssueId(projectTask.getId());

        issues.put(id, projectTask);

        return id;
    }

    public void removeIssue(IssueId issueId) {
        issues.remove(issueId);
    }

    public ProjectTask getIssue(IssueId issueId) {
        return issues.get(issueId);
    }

    public void updateIssue(IssueId issueId, ProjectTask projectTask) {
        issues.put(issueId, projectTask);
    }

    public boolean isExist(IssueId issueId) {
        return issues.containsKey(issueId);
    }

    public int size() {
        return issues.size();
    }
}
