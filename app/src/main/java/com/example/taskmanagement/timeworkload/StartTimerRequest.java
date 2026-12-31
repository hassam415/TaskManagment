package com.example.taskmanagement.timeworkload;

public class StartTimerRequest {
    private String description;

    public StartTimerRequest() {

    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public StartTimerRequest(String description) {
        this.description = description;
    }
}
