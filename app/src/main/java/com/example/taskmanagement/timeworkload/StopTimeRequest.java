package com.example.taskmanagement.timeworkload;

public class StopTimeRequest {

    private String description;
    private Boolean is_billable;

    public StopTimeRequest(String description, Boolean is_billable) {
        this.description = description;
        this.is_billable = is_billable;
    }

    public StopTimeRequest() {

    }
}
