package com.example.taskmanagement.notification;

import java.util.List;
import java.util.function.Consumer;

public class NotificationViewModel {
    public NotificationRepository notificationRepository;

    public NotificationViewModel(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }
    public void insertNotification(Notification_Entity notificationEntity){
        notificationRepository.insertNotification(notificationEntity);
    }
    public void getNotificationsByUserId(
            int userId,
            Consumer<List<Notification_Entity>> callback) {

        notificationRepository.getNotificationsByUserId(userId, callback);
    }
    public void markAsRead(int notificationId){
        notificationRepository.markAsRead(notificationId);
    }
}
