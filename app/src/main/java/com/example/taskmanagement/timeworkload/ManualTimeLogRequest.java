package com.example.taskmanagement.timeworkload;

public class ManualTimeLogRequest {
    private double hours;
    private String description;
    private Boolean is_billable;
    private String started_at;
    private String ended_at;

    public ManualTimeLogRequest(
            double hours,
            String description,
            Boolean is_billable,
            String started_at,
            String ended_at
    ) {
        this.hours = hours;
        this.description = description;
        this.is_billable = is_billable;
        this.started_at = started_at;
        this.ended_at = ended_at;
    }

    public double getHours() {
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

    public Boolean getIs_billable() {
        return is_billable;
    }

    public void setIs_billable(Boolean is_billable) {
        this.is_billable = is_billable;
    }

    public String getStarted_at() {
        return started_at;
    }

    public void setStarted_at(String started_at) {
        this.started_at = started_at;
    }

    public String getEnded_at() {
        return ended_at;
    }

    public void setEnded_at(String ended_at) {
        this.ended_at = ended_at;
    }

    public ManualTimeLogRequest() {

    }
}
