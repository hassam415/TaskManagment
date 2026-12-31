package com.example.taskmanagement.callback;

import android.content.Intent;
import android.icu.text.SimpleDateFormat;
import android.icu.util.TimeZone;

import com.example.taskmanagement.LoginActivity;
import com.example.taskmanagement.MyApplication;
import com.example.taskmanagement.api.ApiSesson;
import com.example.taskmanagement.response.APIResponse;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public abstract class ApiResponseCallback<T> implements Callback<APIResponse<T>>, ResponseCallback<T> {


    @Override
    public void onResponse(Call<APIResponse<T>> call, Response<APIResponse<T>> response) {

        if (response.isSuccessful()) {
            onSuccess(response.body().getData(), "Success");
        }
        else {
            try {
                String error = response.errorBody().string();
                JSONObject jsonObject = new JSONObject(error);
                String message = jsonObject.getString("message");

                onError(message);
            } catch (IOException | JSONException e) {
                onError(e.getLocalizedMessage());

            }
        }
        if (response.code()==401){
            ApiSesson.clearSession(MyApplication.getInstance());

            Intent intent = new Intent(
                    MyApplication.getInstance(),
                    LoginActivity.class
            );

            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                    Intent.FLAG_ACTIVITY_CLEAR_TASK);

            MyApplication.getInstance().startActivity(intent);

            return;
        }
    }

    @Override
    public void onFailure(Call<APIResponse<T>> call, Throwable throwable) {
        onError(throwable.getLocalizedMessage());
    }

}
