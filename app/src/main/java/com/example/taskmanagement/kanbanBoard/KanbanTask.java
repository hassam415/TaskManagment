
package com.example.taskmanagement.kanbanBoard;

import com.example.taskmanagement.project.Project;
import com.example.taskmanagement.task.StatusTransition;
import com.example.taskmanagement.task.Team;
import com.example.taskmanagement.user.User;

import java.util.List;

public class KanbanTask {

    private String id;
    private String reference_code;
    private String title;
    private String description;

    private KanbanTaskDetail status;
    private KanbanTaskDetail priority;

    private String status_label;
    private String priority_label;

    private int progress_percentage;
    private boolean is_overdue;

    private Project project;
    private Team team;
    private User assigned_to;
    private User creator;
    private List<User> assignees;

    private int checklists_count;
    private int completed_checklists_count;
    private int comments_count;
    private int attachments_count;

    private String due_date;
    private String formatted_due_date;
    private String created_at;
    private String formatted_created_at;
    private String updated_at;
    private String formatted_updated_at;

    private List<StatusTransition> allowed_transitions;



    public String getReference_code() {
        return reference_code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public KanbanTaskDetail getStatus() {
        return status;
    }

    public KanbanTaskDetail getPriority() {
        return priority;
    }

    public String getStatus_label() {
        return status_label;
    }

    public String getPriority_label() {
        return priority_label;
    }

    public int getProgress_percentage() {
        return progress_percentage;
    }

    public boolean isIs_overdue() {
        return is_overdue;
    }

    public Project getProject() {
        return project;
    }

    public Team getTeam() {
        return team;
    }

    public User getAssigned_to() {
        return assigned_to;
    }

    public User getCreator() {
        return creator;
    }

    public List<User> getAssignees() {
        return assignees;
    }

    public int getChecklists_count() {
        return checklists_count;
    }

    public int getCompleted_checklists_count() {
        return completed_checklists_count;
    }

    public int getComments_count() {
        return comments_count;
    }

    public int getAttachments_count() {
        return attachments_count;
    }

    public String getDue_date() {
        return due_date;
    }

    public String getFormatted_due_date() {
        return formatted_due_date;
    }

    public String getCreated_at() {
        return created_at;
    }

    public String getFormatted_created_at() {
        return formatted_created_at;
    }

    public String getUpdated_at() {
        return updated_at;
    }

    public String getFormatted_updated_at() {
        return formatted_updated_at;
    }

    public List<StatusTransition> getAllowed_transitions() {
        return allowed_transitions;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setStatus(KanbanTaskDetail status) {
        this.status = status;
    }

    public void setPriority(KanbanTaskDetail priority) {
        this.priority = priority;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public void setAssigned_to(User assigned_to) {
        this.assigned_to = assigned_to;
    }

    public void setAllowed_transitions(List<StatusTransition> allowed_transitions) {
        this.allowed_transitions = allowed_transitions;
    }
}
