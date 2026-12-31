package com.example.taskmanagement.timeworkload;

public class ActiveTime {
    int id;
    String started_at,formatted_started_at,description;

    public ActiveTime(int id, String started_at, String formatted_started_at, String description) {
        this.id = id;
        this.started_at = started_at;
        this.formatted_started_at = formatted_started_at;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStarted_at() {
        return started_at;
    }

    public void setStarted_at(String started_at) {
        this.started_at = started_at;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFormatted_started_at() {
        return formatted_started_at;
    }

    public void setFormatted_started_at(String formatted_started_at) {
        this.formatted_started_at = formatted_started_at;
    }
}
