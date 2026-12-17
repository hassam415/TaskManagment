package com.example.taskmanagement.notification;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.taskmanagement.fmc_Debug.FmcDAO;
import com.example.taskmanagement.fmc_Debug.Fmc_Entity;

@Database(entities = {Notification_Entity.class, Fmc_Entity.class},version = 4)
public abstract class NotificationDatabase extends RoomDatabase {
    public abstract NotificationDAO notificationDAO();
    public abstract FmcDAO fmcDAO();
    public static final String DATABASE_NAME="NotificationData";

}
