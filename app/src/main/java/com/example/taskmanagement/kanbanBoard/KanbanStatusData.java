package com.example.taskmanagement.kanbanBoard;

public class KanbanStatusData {
    private KanbanColum columns;
    int total_tasks;

    public KanbanColum getColumns() {
        return columns;
    }

    public KanbanStatusData(KanbanColum columns, int total_tasks) {
        this.columns = columns;
        this.total_tasks = total_tasks;
    }

    public void setColumns(KanbanColum columns) {
        this.columns = columns;
    }

    public KanbanStatusData() {
    }


    public int getTotal_tasks() {
        return total_tasks;
    }

    public void setTotal_tasks(int total_tasks) {
        this.total_tasks = total_tasks;
    }


}
