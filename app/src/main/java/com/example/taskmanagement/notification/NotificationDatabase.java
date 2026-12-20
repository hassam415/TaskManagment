package com.example.taskmanagement.notification;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.taskmanagement.fcmdebug.FcmDAO;
import com.example.taskmanagement.fcmdebug.FcmEntity;

@Database(entities = {Notification_Entity.class, FcmEntity.class},version = 4)
public abstract class NotificationDatabase extends RoomDatabase {
    public abstract NotificationDAO notificationDAO();
    public abstract FcmDAO fmcDAO();
    public static final String DATABASE_NAME="NotificationData";

}
