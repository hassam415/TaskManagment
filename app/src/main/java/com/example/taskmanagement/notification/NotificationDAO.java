package com.example.taskmanagement.notification;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface NotificationDAO {
    @Insert
    void insertNotification(NotificationEntity notificationEntity);
    @Query("SELECT * FROM NotificationEntity WHERE user_id=:userId ORDER BY id DESC")
    List<NotificationEntity>getNotificationList(int userId);
    @Query("UPDATE NotificationEntity SET isRead=1 WHERE id= :notificationId")
    void markasRead(int notificationId);
}
