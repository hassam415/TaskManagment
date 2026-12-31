package com.example.taskmanagement.user;

import android.util.Log;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModel;

import com.example.taskmanagement.LoginRequest;
import com.example.taskmanagement.LoginResponse;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.profile.UpdateProfileRequest;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.response.LogoutResponse;

import java.util.List;

public class AuthViewModel extends ViewModel {
    private AuthRepository authRepository;
    public ObservableArrayList<User> users = new ObservableArrayList<>();
    public ObservableField<User>user = new ObservableField<>();
    public ObservableField<Boolean>isLoading=new ObservableField<>();

    public AuthViewModel(AuthRepository authRepository) {
        this.authRepository = authRepository;

        Log.e("AuthViewModel: ", "Created");
    }

    public void login(String email, String password, String fcmPlatform, ResponseCallback<LoginResponse> callback) {
        authRepository.login(email, password, fcmPlatform, callback);
    }

    public void getUserList(ResponseCallback<List<User>> responseCallback) {
        authRepository.getUser(responseCallback);
    }

    public void creatUser(RequestUser requestUser, ResponseCallback responseCallback) {
        authRepository.creatUser(requestUser, responseCallback);
    }

    public void deleteUser(int Id, ResponseCallback responseCallback) {
        authRepository.delete(Id, responseCallback);
    }

    public void getCurrentUser(ResponseCallback<List<User>>responseCallback) {
        isLoading.set(true);
        authRepository.getListUser(new ApiResponseCallback<List<User>>() {
            @Override
            public void onSuccess(List<User> data, String message) {
                users.clear();
               users.addAll(data);
                isLoading.set(false);
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {

                isLoading.set(false);
                responseCallback.onError(message);
            }
        });
    }

    public void UpdateUser(int id, RequestUser requestUser, ResponseCallback responseCallback) {
        authRepository.updateUser(id, requestUser, responseCallback);
    }

    public void getAuthMe() {
        authRepository.getAuthMe(new ApiResponseCallback<User>() {
            @Override
            public void onSuccess(User data, String message) {

                user.set(data);

            }

            @Override
            public void onError(String message) {

            }
        });
    }

    public void updateCurrentMe(UpdateProfileRequest request, ResponseCallback<User> responseCallback) {
        authRepository.UpdateCurrentMe(request, responseCallback);
    }

    public void logout(String token, ResponseCallback<LogoutResponse> responseCallback) {
        authRepository.Logout(token, responseCallback);
    }

    public void updatePassword(PasswordReq passwordReq, ResponseCallback<User> responseCallback) {
        authRepository.updatePassword(passwordReq, responseCallback);
    }

    public void adminUpdatePassword(int id, PasswordRequest passwordRequest, ResponseCallback<User> responseCallback) {
        authRepository.adminChangePassword(id, passwordRequest, responseCallback);
    }
    public void deleteDeviceToken(
            String token,
            ResponseCallback<String> callback) {

        authRepository.deleteDeviceToken(token, callback);
    }
}
