package com.example.taskmanagement;

import android.app.Application;

import androidx.room.Room;

import com.example.taskmanagement.notification.NotificationDatabase;

public class MyApplication extends Application {

    private static MyApplication instance;
    private NotificationDatabase database;

    @Override
    public void onCreate() {
        super.onCreate();

        instance = this;

        database = Room.databaseBuilder(
                getApplicationContext(),
                NotificationDatabase.class,
                "NotificationData"
        ).build();
    }

    public static MyApplication getInstance() {
        return instance;
    }

    public NotificationDatabase getDatabase() {
        return database;
    }
}