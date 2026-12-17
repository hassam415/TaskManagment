package com.example.taskmanagement.fmc_Debug;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "fmc_entity")
public class Fmc_Entity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    String title,body,data,dateTime;

    public Fmc_Entity() {
    }

    public Fmc_Entity(String title, String body, String data, String dateTime) {
        this.title = title;
        this.body = body;
        this.data = data;
        this.dateTime = dateTime;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }
}
