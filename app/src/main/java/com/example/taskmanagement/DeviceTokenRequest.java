package com.example.taskmanagement;

public class DeviceTokenRequest {
    String token;
    String platform;
    String device_name;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getDevice_name() {
        return device_name;
    }

    public void setDevice_name(String device_name) {
        this.device_name = device_name;
    }

    public DeviceTokenRequest(String token, String device_name, String platform) {
        this.token = token;
        this.device_name = device_name;
        this.platform = platform;
    }
}
