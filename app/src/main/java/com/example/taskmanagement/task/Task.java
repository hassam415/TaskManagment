
package com.example.taskmanagement.task;

import com.example.taskmanagement.user.User;
import com.example.taskmanagement.project.Project;
import com.google.firebase.Timestamp;
import com.google.gson.annotations.SerializedName;

import java.util.List;
import java.util.Locale;

public class Task {

    // Existing Firebase fields
    private String title;

    private String statusId;
    private String periorityId;
    private String categoryId;
    private List<String> selecteduser;
    private List<String> selectedImges;
    private String id;
    private Timestamp times_tamp;

    // REST API fields
    private String description;
    private String category;
    private String estimated_hours;
    private String start_date;
    private String due_date;
    private String reference_code;
    private String progress_percentage;

    public String assignee_ids;
    public int reviewer_id;
    private int task_number;
    private double actual_hours;
    private boolean is_overdue;

    public int getTask_number() {
        return task_number;
    }

    public void setTask_number(int task_number) {
        this.task_number = task_number;
    }

    public double getActual_hours() {
        return actual_hours;
    }

    public void setActual_hours(double actual_hours) {
        this.actual_hours = actual_hours;
    }

    public boolean isIs_overdue() {
        return is_overdue;
    }

    public void setIs_overdue(boolean is_overdue) {
        this.is_overdue = is_overdue;
    }

    public Project getProjects() {
        return projects;
    }

    public void setProjects(Project projects) {
        this.projects = projects;
    }

    // API priority object
    @SerializedName("project")
    private Project projects;
    @SerializedName("project_id")
    private  int project_id;
    @SerializedName("priority")
    private TaskDetail priority;
    @SerializedName("reviewer")
    private User reviewer;

    public User getReviewer() {
        return reviewer;
    }

    public void setReviewer(User reviewer) {
        this.reviewer = reviewer;
    }
    // API status object
    private TaskDetail status;

    // Separate Team model
    @SerializedName("team")
    private Team team;

    // API team ID used when creating/updating a task
    @SerializedName("team_id")
    private int team_id;
    @SerializedName("assignees")
    private List<User> assignees;
    @SerializedName("allowed_transitions")
private List<StatusTransition>allowed_transitions;

    public List<StatusTransition> getAllowed_transitions() {
        return allowed_transitions;
    }

    public void setAllowed_transitions(List<StatusTransition> allowed_transitions) {
        this.allowed_transitions = allowed_transitions;
    }

    public List<User> getAssignees() {
        return assignees;
    }

    public void setAssignees(List<User> assignees) {
        this.assignees = assignees;
    }

    public Task() {
        // Required by Gson and Firebase
    }

    public int getProject_id() {
        return project_id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setProject_id(int project_id) {
        this.project_id = project_id;
    }
// Existing constructor preserved


    public Task(String title, String statusId, String periorityId, String categoryId, List<String> selecteduser, List<String> selectedImges, String id, Timestamp times_tamp, String description, String category, String estimated_hours, String start_date, String due_date, String reference_code, String progress_percentage, String assignee_ids, int reviewer_id, Project projects, int project_id, TaskDetail priority, User reviewer, TaskDetail status, Team team, int team_id, List<User> assignees) {
        this.title = title;
        this.statusId = statusId;
        this.periorityId = periorityId;
        this.categoryId = categoryId;
        this.selecteduser = selecteduser;
        this.selectedImges = selectedImges;
        this.id = id;
        this.times_tamp = times_tamp;
        this.description = description;
        this.category = category;
        this.estimated_hours = estimated_hours;
        this.start_date = start_date;
        this.due_date = due_date;
        this.reference_code = reference_code;
        this.progress_percentage = progress_percentage;
        this.assignee_ids = assignee_ids;
        this.reviewer_id = reviewer_id;
        this.projects = projects;
        this.project_id = project_id;
        this.priority = priority;
        this.reviewer = reviewer;
        this.status = status;
        this.team = team;
        this.team_id = team_id;
        this.assignees = assignees;
    }

    public int getReviewer_id() {
        return reviewer_id;
    }

    public void setReviewer_id(int reviewer_id) {
        this.reviewer_id = reviewer_id;
    }

    // Nested class for API priority and status objects
    public static class TaskDetail {

        private int id;
        private String value;
        private String label;
        private String name;

        public TaskDetail() {
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public String getLabel() {
            if (label != null && !label.isEmpty()) {
                return label;
            }

            if (value != null && !value.isEmpty()) {
                return value.substring(0, 1).toUpperCase(Locale.ROOT)
                        + value.substring(1).toLowerCase(Locale.ROOT);
            }

            return "";
        }

        public void setLabel(String label) {
            this.label = label;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    // Title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Firebase description

    // API priority object
    public TaskDetail getPriority() {
        return priority;
    }

    public void setPriority(TaskDetail priority) {
        this.priority = priority;

        if (priority != null && priority.getValue() != null) {
            this.periorityId = priority.getValue();
        }
    }

    // Priority value for existing code
    public String getPeriority() {
        if (priority != null && priority.getValue() != null) {
            return priority.getValue();
        }
        return periorityId;
    }

    public void setPeriority(String priorityValue) {
        this.periorityId = priorityValue;

        if (priorityValue == null || priorityValue.trim().isEmpty()) {
            this.priority = null;
            return;
        }

        String value = priorityValue.trim().toLowerCase(Locale.ROOT);

        TaskDetail detail = new TaskDetail();
        detail.setValue(value);
        detail.setLabel(
                value.substring(0, 1).toUpperCase(Locale.ROOT)
                        + value.substring(1)
        );

        this.priority = detail;
    }

    public String getPeriorityId() {
        return periorityId;
    }

    public void setPeriorityId(String periorityId) {
        this.periorityId = periorityId;
    }

    // Status object
    public TaskDetail getStatus() {
        return status;
    }

    public void setStatus(TaskDetail status) {
        this.status = status;
    }

    // Existing Firebase status ID
    public String getStatusId() {
        return statusId;
    }

    public void setStatusId(String statusId) {
        this.statusId = statusId;
    }

    // Category
    public String getCategory() {
        return category != null ? category : categoryId;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    // Estimated hours
    public String getEstimated_hours() {
        return estimated_hours;
    }

    public void setEstimated_hours(String estimated_hours) {
        this.estimated_hours = estimated_hours;
    }

    // Start date
    public String getStart_date() {
        return start_date;
    }

    public void setStart_date(String start_date) {
        this.start_date = start_date;
    }

    // Due date
    public String getDue_date() {
        return due_date;
    }

    public void setDue_date(String due_date) {
        this.due_date = due_date;
    }

    // Reference code
    public String getReference_code() {
        return reference_code;
    }

    public void setReference_code(String reference_code) {
        this.reference_code = reference_code;
    }

    // Progress percentage
    public String getProgress_percentage() {
        return progress_percentage;
    }

    public void setProgress_percentage(String progress_percentage) {
        this.progress_percentage = progress_percentage;
    }

    // Separate Team model
    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    // Team ID
    public int getTeam_id() {
        return team_id;
    }

    public void setTeam_id(int team_id) {
        this.team_id = team_id;
    }

    // Alternative camelCase methods
    public int getTeamId() {
        return team_id;
    }

    public void setTeamId(int teamId) {
        this.team_id = teamId;
    }

    public void setTeamName(String teamName) {
        if (this.team == null) {
            this.team = new Team();
        }
        this.team.setName(teamName);
    }

    // Task ID
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // Firebase timestamp
    public Timestamp getTimes_tamp() {
        return times_tamp;
    }

    public void setTimes_tamp(Timestamp times_tamp) {
        this.times_tamp = times_tamp;
    }

    // Assigned users
    public List<String> getSelecteduser() {
        return selecteduser;
    }

    public void setSelecteduser(List<String> selecteduser) {
        this.selecteduser = selecteduser;
    }

    // Selected images
    public List<String> getSelectedImges() {
        return selectedImges;
    }

    public void setSelectedImges(List<String> selectedImges) {
        this.selectedImges = selectedImges;
    }

    // Assignee IDs
    public String getAssignee_ids() {
        return assignee_ids;
    }

    public void setAssignee_ids(String assignee_ids) {
        this.assignee_ids = assignee_ids;
    }

}
