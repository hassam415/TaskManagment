package com.example.taskmanagement.report;

import com.example.taskmanagement.dashboard.PriorityItem;
import com.google.gson.annotations.SerializedName;

public class PriorityDistribution {
    @SerializedName("low")
    public PriorityItem low;

    @SerializedName("normal")
    public PriorityItem normal;

    @SerializedName("high")
    public PriorityItem high;
    @SerializedName("urgent")
    public PriorityItem urgent;

    public PriorityItem getLow() {
        return low;
    }

    public void setLow(PriorityItem low) {
        this.low = low;
    }

    public PriorityItem getNormal() {
        return normal;
    }

    public void setNormal(PriorityItem normal) {
        this.normal = normal;
    }

    public PriorityItem getHigh() {
        return high;
    }

    public void setHigh(PriorityItem high) {
        this.high = high;
    }

    public PriorityItem getUrgent() {
        return urgent;
    }

    public void setUrgent(PriorityItem urgent) {
        this.urgent = urgent;
    }
}
