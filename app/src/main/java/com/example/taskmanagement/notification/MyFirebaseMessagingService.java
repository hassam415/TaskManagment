package com.example.taskmanagement.notification;

import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.example.taskmanagement.DeviceTokenRequest;
import com.example.taskmanagement.MyApplication;
import com.example.taskmanagement.api.ApiClient;
import com.example.taskmanagement.api.ApiSesson;
import com.example.taskmanagement.fcmdebug.FcmEntity;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

import org.json.JSONException;
import org.json.JSONObject;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MyFirebaseMessagingService extends FirebaseMessagingService {

    private static final String TAG = "FCM_NOTIFICATION";
    NotificationDatabase database;


    @Override
    public void onMessageReceived(@NonNull RemoteMessage message) {
        super.onMessageReceived(message);

        Log.d(TAG, "Message received from: " + message.getFrom());
        Log.d(TAG, "Callback Triggered");

        Log.d("FCM_TEST", "========== CALLBACK STARTED ==========");
        Log.d("FCM_TEST", "Message From: " + message.getFrom());
        Log.d("FCM_TEST", "Notification: " + message.getNotification());
        Log.d("FCM_TEST", "Data: " + message.getData().toString());
        String title = "Task Management";
        String description = "";
        Log.d(TAG, "========== FCM MESSAGE START ==========");

        Log.d(TAG, "From: " + message.getFrom());

        if (message.getNotification() != null) {
            Log.d(TAG, "Notification Title: "
                    + message.getNotification().getTitle());

            Log.d(TAG, "Notification Body: "
                    + message.getNotification().getBody());
        } else {
            Log.d(TAG, "Notification Payload: NULL");
        }


        Log.d(TAG, "Data Payload: " + message.getData());


        for (String key : message.getData().keySet()) {
            Log.d(TAG, "Data Key: " + key
                    + " | Value: " + message.getData().get(key));
        }

        Log.d(TAG, "========== FCM MESSAGE END ==========");


        Log.d(TAG, "========== FCM DEBUG START ==========");


        if (message.getNotification() != null) {
            title = message.getNotification().getTitle();
            description = message.getNotification().getBody();
        } else {
            title = message.getData().get("title");
            description = message.getData().get("body");
        }

        String data = message.getData().toString();

        String dateTime = new java.text.SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss",
                java.util.Locale.getDefault()
        ).format(new java.util.Date());

        Log.d(TAG, "CALLBACK RECEIVED");
        Log.d(TAG, "Title: " + title);
        Log.d(TAG, "Body: " + description);
        Log.d(TAG, "Data: " + data);
        Log.d(TAG, "Date Time: " + dateTime);

        try {
            NotificationDatabase db =
                    MyApplication.getInstance().getDatabase();

            FcmEntity entity = new FcmEntity(
                    title,
                    description,
                    data,
                    dateTime
            );

            db.fmcDAO().insertData(entity);

            Log.d(TAG, "ROOM INSERT SUCCESS");

        } catch (Exception e) {
            Log.e(TAG, "ROOM INSERT FAILED", e);
        }

        Log.d(TAG, "========== FCM DEBUG END ==========");


        if (message.getNotification() != null) {
            if (message.getNotification().getTitle() != null) {
                title = message.getNotification().getTitle();
            }

            if (message.getNotification().getBody() != null) {
                description = message.getNotification().getBody();
            }
        } else {
            if (message.getData().containsKey("title")) {
                title = message.getData().get("title");
            }

            if (message.getData().containsKey("body")) {
                description = message.getData().get("body");
            }
        }
        database = MyApplication.getInstance().getDatabase();
        NotificationDAO notificationDAO = database.notificationDAO();
        NotificationRepository notificationRepository = new NotificationRepository(notificationDAO);
        NotificationViewModel notificationViewModel = new NotificationViewModel(notificationRepository);
        int userID = ApiSesson.getUserId(this);
        Log.e(TAG, "onMessageReceived: UserId" + userID);
        JSONObject object = new JSONObject();

        try {
            object.put("title", title);
            object.put("body", description);
            object.put("data", new JSONObject(message.getData()));


            Notification_Entity notificationEntity = new Notification_Entity(0, userID, title, description, object.toString(), System.currentTimeMillis());
            notificationViewModel.insertNotification(notificationEntity);
            Log.d(TAG, "Data Save in Room Database ");
        } catch (JSONException e) {
            Log.e(TAG, "JSON creation error: ", e);
        }

        NotificationHelper.creatNotificationChannel(this);
        String taskId=message.getData().get("task_id");
        NotificationHelper.showNotification(this,title,description,taskId);
    }

    @Override
    public void onNewToken(@NonNull String token) {
        super.onNewToken(token);

        Log.d(TAG, "New FCM Token generated");
        ApiSesson.saveFCMToken(this,token);
        DeviceTokenRequest deviceTokenRequest=new DeviceTokenRequest(token,"android","mobile-app");
        ApiClient.getApiService().postDeviceToken(deviceTokenRequest).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()){
                    Toast.makeText(MyFirebaseMessagingService.this, "FCM Token Registered SuccessFully", Toast.LENGTH_SHORT).show();
                }else {
                    Log.e(TAG, "FCM TOKEN REGISTRATION FAILED: "
                            + response.code());
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable throwable) {
                Log.e(TAG, "FCM TOKEN API ERROR: "
                        +throwable.getMessage());
            }
        });

    }
}