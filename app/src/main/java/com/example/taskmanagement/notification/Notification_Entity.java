package com.example.taskmanagement.notification;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "notifications")
public class Notification_Entity {
    @PrimaryKey(autoGenerate = true)
    int id;
    @ColumnInfo(name = "user_id")
    int userId;
    private String title, body, dataJson;
    private long receviedAt;
    private boolean isRead = false;

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }

    public Notification_Entity() {
    }

    public Notification_Entity(int id, int userId, String title, String body, String dataJson, long receviedAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.body = body;
        this.dataJson = dataJson;
        this.receviedAt = receviedAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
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

    public String getDataJson() {
        return dataJson;
    }

    public void setDataJson(String dataJson) {
        this.dataJson = dataJson;
    }

    public long getReceviedAt() {
        return receviedAt;
    }

    public void setReceviedAt(long receviedAt) {
        this.receviedAt = receviedAt;
    }
}
