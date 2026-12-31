package com.example.taskmanagement.api;

import android.content.Context;
import android.content.SharedPreferences;

public class ApiSesson {

    private static String access_Token;
    private static int userId;
    private static final String PRE_NAME = "AppSession";
    private static final String TOKEN_KEY = "access_token";
    private static final String USER_ID_KEY="user_id";
    private static final String FCM_TOKEN_KEY="fcm_token";

    // Retrofit interceptor ke liye
    public static String getAccess_Token() {
        return access_Token;
    }

    // Login ke waqt token save karne ke liye
    public static void setAccess_Token(Context context, String token) {

        access_Token = token;

        SharedPreferences sharedPreferences =
                context.getSharedPreferences(PRE_NAME, Context.MODE_PRIVATE);

        sharedPreferences.edit()
                .putString(TOKEN_KEY, token)
                .apply();
    }

    // App restart hone par saved token load karne ke liye
    public static String getAccess_Token(Context context) {

        SharedPreferences sharedPreferences =
                context.getSharedPreferences(PRE_NAME, Context.MODE_PRIVATE);

        access_Token = sharedPreferences.getString(TOKEN_KEY, null);

        return access_Token;
    }

    // Logout ke waqt
    public static void clearSession(Context context) {

        access_Token = null;
        userId = -1;

        SharedPreferences sharedPreferences =
                context.getSharedPreferences(PRE_NAME, Context.MODE_PRIVATE);

        sharedPreferences.edit()
                .remove(TOKEN_KEY)
                .remove(USER_ID_KEY)
                .apply();
    }
    public static void setUserId(Context context,int id){
        userId=id;
        SharedPreferences sharedPreferences=context.getSharedPreferences(PRE_NAME,Context.MODE_PRIVATE);
        sharedPreferences.edit().putInt(USER_ID_KEY,id).apply();
    }
    public static int getUserId(Context context){
        SharedPreferences sharedPreferences=context.getSharedPreferences(PRE_NAME,Context.MODE_PRIVATE);
        userId=sharedPreferences.getInt(USER_ID_KEY,-1);
        return userId;
    }

    public static void saveFCMToken(Context context, String token) {

        SharedPreferences sharedPreferences =
                context.getSharedPreferences(PRE_NAME, Context.MODE_PRIVATE);

        sharedPreferences.edit()
                .putString(FCM_TOKEN_KEY, token)
                .apply();
    }


    public static String getFCMToken(Context context) {

        SharedPreferences sharedPreferences =
                context.getSharedPreferences(PRE_NAME, Context.MODE_PRIVATE);

        return sharedPreferences.getString(FCM_TOKEN_KEY, null);
    }

    public static void clearFCMToken(Context context) {

        SharedPreferences sharedPreferences =
                context.getSharedPreferences(PRE_NAME, Context.MODE_PRIVATE);

        sharedPreferences.edit()
                .remove(FCM_TOKEN_KEY)
                .apply();
    }
}