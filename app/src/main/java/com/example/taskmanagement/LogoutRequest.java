package com.example.taskmanagement;

public class LogoutRequest {
    String fcm_token;

    public String getToken() {
        return fcm_token;
    }

    public LogoutRequest() {
    }

    public LogoutRequest(String token) {
        this.fcm_token = token;
    }

    public void setToken(String token) {
        this.fcm_token = token;
    }
}
