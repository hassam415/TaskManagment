package com.example.taskmanagement.response;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class APIResponse<T>{

    String message;
    T data;

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }
}
