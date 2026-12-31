
package com.example.taskmanagement.timeworkload;

import java.util.List;

public class TimeLogResponse {

    private double actual_hours;
    private double estimated_hours;
    private ActiveTime active_timer;
    private List<TimeLogs> logs;

    public double getActual_hours() {
        return actual_hours;
    }

    public void setActual_hours(double actual_hours) {
        this.actual_hours = actual_hours;
    }

    public double getEstimated_hours() {
        return estimated_hours;
    }

    public void setEstimated_hours(double estimated_hours) {
        this.estimated_hours = estimated_hours;
    }

    public ActiveTime getActive_timer() {
        return active_timer;
    }

    public void setActive_timer(ActiveTime active_timer) {
        this.active_timer = active_timer;
    }

    public List<TimeLogs> getData() {
        return logs;
    }

    public void setData(List<TimeLogs> data) {
        this.logs = data;
    }
}
