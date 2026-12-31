package com.example.taskmanagement.timeworkload;

import com.example.taskmanagement.user.User;

public class TimeLogs {
    int id,task_id;
    double hours;
    String description;
    private boolean is_billable;
    private User user;

    public TimeLogs(int id, int task_id, double hours, String description, boolean is_billable, User user, String started_at, String formatted_started_at, String stopped_at, String formatted_stopped_at, String created_at, String formatted_created_at) {
        this.id = id;
        this.task_id = task_id;
        this.hours = hours;
        this.description = description;
        this.is_billable = is_billable;
        this.user = user;
        this.started_at = started_at;
        this.formatted_started_at = formatted_started_at;
        this.stopped_at = stopped_at;
        this.formatted_stopped_at = formatted_stopped_at;
        this.created_at = created_at;
        this.formatted_created_at = formatted_created_at;
    }

    private String started_at,formatted_started_at,stopped_at,formatted_stopped_at,created_at,formatted_created_at;

    public TimeLogs() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTask_id() {
        return task_id;
    }

    public void setTask_id(int task_id) {
        this.task_id = task_id;
    }

    public
    double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        this.hours = hours;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isIs_billable() {
        return is_billable;
    }

    public void setIs_billable(boolean is_billable) {
        this.is_billable = is_billable;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getStarted_at() {
        return started_at;
    }

    public void setStarted_at(String started_at) {
        this.started_at = started_at;
    }

    public String getStopped_at() {
        return stopped_at;
    }

    public void setStopped_at(String stopped_at) {
        this.stopped_at = stopped_at;
    }

    public String getFormatted_started_at() {
        return formatted_started_at;
    }

    public void setFormatted_started_at(String formatted_started_at) {
        this.formatted_started_at = formatted_started_at;
    }

    public String getFormatted_stopped_at() {
        return formatted_stopped_at;
    }

    public void setFormatted_stopped_at(String formatted_stopped_at) {
        this.formatted_stopped_at = formatted_stopped_at;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getFormatted_created_at() {
        return formatted_created_at;
    }

    public void setFormatted_created_at(String formatted_created_at) {
        this.formatted_created_at = formatted_created_at;
    }
}





