package com.example.taskmanagement.user;

import com.example.taskmanagement.api.ApiClient;
import com.example.taskmanagement.api.ApiService;
import com.example.taskmanagement.LoginRequest;
import com.example.taskmanagement.profile.UpdateProfileRequest;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.response.LogoutResponse;
import com.google.gson.JsonObject;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthRepository {

    private final ApiService apiService;

    public AuthRepository() {
        apiService = ApiClient.getRetrofit().create(ApiService.class);
    }



    public interface TaskCallBack {
        void OnSuccess(JsonObject jsonReader);

        void Onerror(String message);
    }

    public void login(String email, String password, ResponseCallback<User> callback) {

        LoginRequest request = new LoginRequest(email, password);

        apiService.login(request).enqueue(new ApiResponseCallback<User>() {
            @Override
            public void onSuccess(User data, String message) {
                callback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
callback.onError(message);
            }
        });
    }

    public void getUser(ResponseCallback<List<User>> responseCallback) {
        apiService.getUsers().enqueue(new ApiResponseCallback<List<User>>() {
            @Override
            public void onSuccess(List<User> data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void creatUser(RequestUser requestUser, ResponseCallback responseCallback) {
        apiService.creatUser(requestUser).enqueue(new ApiResponseCallback<User>() {
            @Override
            public void onSuccess(User data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void delete(int Id, ResponseCallback responseCallback) {
        apiService.delete(Id).enqueue(new ApiResponseCallback<User>() {
            @Override
            public void onSuccess(User data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void getListUser(ResponseCallback<List<User>> responseCallback) {
        apiService.getUser().enqueue(new ApiResponseCallback<List<User>>() {
            @Override
            public void onSuccess(List<User> data, String message) {
                responseCallback.onSuccess(data,message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void updateUser(int userID, RequestUser requestUser, ResponseCallback responseCallback) {
        apiService.updateUser(userID, requestUser).enqueue(new ApiResponseCallback<User>() {
            @Override
            public void onSuccess(User data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void getAuthMe(ResponseCallback<User> responseCallback) {
        apiService.getAuthMe().enqueue(new ApiResponseCallback<User>() {
            @Override
            public void onSuccess(User data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void UpdateCurrentMe(UpdateProfileRequest request, ResponseCallback<User> responseCallback) {
        apiService.UpdateAuth(request).enqueue(new ApiResponseCallback<User>() {
            @Override
            public void onSuccess(User data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void Logout(ResponseCallback<LogoutResponse> responseCallback) {
        apiService.logout().enqueue(new Callback<LogoutResponse>() {
            @Override
            public void onResponse(Call<LogoutResponse> call, Response<LogoutResponse> response) {
                responseCallback.onSuccess(response.body(), "Success");
            }

            @Override
            public void onFailure(Call<LogoutResponse> call, Throwable throwable) {
                responseCallback.onError(throwable.getMessage());
            }
        });
    }
    public void updatePassword(PasswordReq passwordReq,ResponseCallback<User>responseCallback){
        apiService.changePassword(passwordReq).enqueue(new ApiResponseCallback<User>() {
            @Override
            public void onSuccess(User data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

public void adminChangePassword(int id ,PasswordRequest passwordRequest,ResponseCallback<User>responseCallback){
        apiService.adminChangePassword(id, passwordRequest).enqueue(new ApiResponseCallback<User>() {
            @Override
            public void onSuccess(User data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }
}