package com.example.taskmanagement.callback;

import com.example.taskmanagement.response.APIResponse;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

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
    }

    @Override
    public void onFailure(Call<APIResponse<T>> call, Throwable throwable) {
        onError(throwable.getLocalizedMessage());
    }
}
