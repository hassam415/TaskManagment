package com.example.taskmanagement.kanbanBoard;

import java.util.List;

public class KanbanTaskData {
    String status,status_label;
    List<KanbanTask> tasks;

    public KanbanTaskData() {
    }

    public KanbanTaskData(String status, String status_label, List<KanbanTask> tasks) {
        this.status = status;
        this.status_label = status_label;
        this.tasks = tasks;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus_label() {
        return status_label;
    }

    public void setStatus_label(String status_label) {
        this.status_label = status_label;
    }

    public List<KanbanTask> getTasks() {
        return tasks;
    }

    public void setTasks(List<KanbanTask> tasks) {
        this.tasks = tasks;
    }
}
