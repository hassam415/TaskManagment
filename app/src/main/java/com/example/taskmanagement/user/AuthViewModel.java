package com.example.taskmanagement.user;

import com.example.taskmanagement.LoginRequest;
import com.example.taskmanagement.LoginResponse;
import com.example.taskmanagement.profile.UpdateProfileRequest;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.response.LogoutResponse;

import java.util.List;

public class AuthViewModel {
    private AuthRepository authRepository;

    public AuthViewModel(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public void login(String email, String password,String fcmPlatform,ResponseCallback<LoginResponse>callback) {
        authRepository.login(email, password, fcmPlatform,callback);
    }

    public void getUserList(ResponseCallback<List<User>>responseCallback) {
        authRepository.getUser(responseCallback);
    }
    public void creatUser(RequestUser requestUser, ResponseCallback responseCallback){
        authRepository.creatUser(requestUser,responseCallback);
    }
    public void deleteUser(int Id,ResponseCallback responseCallback){
        authRepository.delete(Id,responseCallback);
    }
    public void getCurrentUser(ResponseCallback<List<User>> responseCallback){
        authRepository.getListUser(responseCallback);
    }
    public void UpdateUser(int id,RequestUser requestUser,ResponseCallback responseCallback){
        authRepository.updateUser(id,requestUser,responseCallback);
    }
    public void getAuthMe(ResponseCallback<User>responseCallback){
        authRepository.getAuthMe(responseCallback);
    }
    public void updateCurrentMe(UpdateProfileRequest request, ResponseCallback<User>responseCallback){
        authRepository.UpdateCurrentMe(request,responseCallback);
    }
    public void logout(String token ,ResponseCallback<LogoutResponse>responseCallback){
        authRepository.Logout(token,responseCallback);
    }
    public void updatePassword(PasswordReq passwordReq,ResponseCallback<User>responseCallback){
        authRepository.updatePassword(passwordReq,responseCallback);
    }
    public void adminUpdatePassword(int id ,PasswordRequest passwordRequest,ResponseCallback<User>responseCallback){
        authRepository.adminChangePassword(id, passwordRequest, responseCallback);
    }
}
