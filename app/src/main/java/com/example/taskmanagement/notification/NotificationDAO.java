package com.example.taskmanagement.notification;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface NotificationDAO {
    @Insert
    void insertNotification(Notification_Entity notificationEntity);
    @Query("SELECT * FROM notifications WHERE user_id=:userId ORDER BY id DESC")
    List<Notification_Entity> getNotificationList(int userId);
    @Query("UPDATE notifications SET isRead=1 WHERE id= :notificationId")
    void markasRead(int notificationId);
}
