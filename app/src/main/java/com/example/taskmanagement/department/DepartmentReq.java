package com.example.taskmanagement.department;

public class DepartmentReq {
    String name,description;

    public DepartmentReq() {
    }

    public DepartmentReq(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
