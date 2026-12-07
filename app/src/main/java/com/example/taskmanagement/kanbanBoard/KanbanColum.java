package com.example.taskmanagement.kanbanBoard;

public class KanbanColum {
    String status,label;
    int tasks_count;
    boolean is_final;

    public KanbanColum(String status, String label, int tasks_count, boolean is_final) {
        this.status = status;
        this.label = label;
        this.tasks_count = tasks_count;
        this.is_final = is_final;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getTasks_count() {
        return tasks_count;
    }

    public void setTasks_count(int tasks_count) {
        this.tasks_count = tasks_count;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isIs_final() {
        return is_final;
    }

    public void setIs_final(boolean is_final) {
        this.is_final = is_final;
    }
}
