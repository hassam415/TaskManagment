package com.example.taskmanagement.notification;

import static android.content.ContentValues.TAG;

import android.util.Log;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class NotificationRepository {
    public NotificationDAO notificationDAO;
ExecutorService executorService= Executors.newSingleThreadExecutor();
interface CallBack{
    void Onresult(List<NotificationEntity> list);
}
    public NotificationRepository(NotificationDAO notificationDAO) {
        this.notificationDAO = notificationDAO;
    }
    public void insertNotification(NotificationEntity notificationEntity){
        executorService.execute(() -> {
            notificationDAO.insertNotification(notificationEntity);
            Log.e(TAG, "insertNotification: "+"Notification save in database" );
            Log.e(TAG, "insertNotification: "+notificationEntity.getTitle() );
        });
    }
    public void getNotificationsByUserId(
            int userId,
            Consumer<List<NotificationEntity>> callback) {

        executorService.execute(() -> {
            List<NotificationEntity> list =
                    notificationDAO.getNotificationList(userId);

            callback.accept(list);
        });
    }
    public void markAsRead(int notificationId){
    executorService.execute(() -> {
        notificationDAO.markasRead(notificationId);
    });

    }

}
