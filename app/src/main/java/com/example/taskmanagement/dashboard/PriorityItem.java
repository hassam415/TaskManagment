package com.example.taskmanagement.dashboard;

import com.google.gson.annotations.SerializedName;

public class PriorityItem {
    @SerializedName("label")
    public String label;
    @SerializedName("color")
    public String color;
    @SerializedName("count")
    public String count;
}
