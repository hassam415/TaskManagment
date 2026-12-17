package com.example.taskmanagement;

public class LoginRequest {

    private String email;
    private String password,fcm_token,platform;
    private String device_name;

    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
        this.device_name = "mobile-app";
    }
    public String getFcm_token() {
        return fcm_token;
    }

    public void setFcm_token(String fcm_token) {
        this.fcm_token = fcm_token;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getDevice_name() {
        return device_name;
    }
}