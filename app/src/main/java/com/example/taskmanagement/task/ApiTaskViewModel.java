package com.example.taskmanagement.task;

import static android.content.ContentValues.TAG;

import android.content.Intent;
import android.util.Log;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModel;

import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.user.Role;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.response.PaginateResponse;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ApiTaskViewModel extends ViewModel {
    public ApiTaskRepository apiTaskRepository;
    public ObservableArrayList<Task> tasks = new ObservableArrayList<>();
    public ObservableField<Boolean> isLoading=new ObservableField<Boolean>();

    public ApiTaskViewModel(ApiTaskRepository apiTaskRepository) {
        this.apiTaskRepository = apiTaskRepository;
        Log.d(TAG, "ApiTaskViewModel: "+this);
    }

    public void creatTask(
            Task task,
            List<Integer> selectedUserIds,
            ResponseCallback<Task> callback) {

        apiTaskRepository.creatTask(task, selectedUserIds, callback);
    }

    public void getTasks(int page, String search, String status, String prioirty, Integer projectId, Integer teamid, ResponseCallback<List<Task>>responseCallback) {
        isLoading.set(true);
        apiTaskRepository.getTask(page,search,status,prioirty,projectId,teamid, new ApiResponseCallback<>() {
            @Override
            public void onSuccess(PaginateResponse<Task> data, String message) {
                tasks.addAll(data.getData());

                isLoading.set(false);
                responseCallback.onSuccess(data.getData(), message);
            }

            @Override
            public void onError(String message) {
                responseCallback.onError(message);
                isLoading.set(false);
            }
        });
    }

    public void getSingleTask(String taskId, ResponseCallback<Task> taskCallBack) {
        apiTaskRepository.getSingleTask(taskId, taskCallBack);
    }

    public void delettask(String taskId, ResponseCallback<Task> callback) {
        apiTaskRepository.DeleteTask(taskId, callback);
    }

    public void updateTask(String id, UpdateTask task, ResponseCallback<Task> taskCallBack) {
        apiTaskRepository.updateTask(id, task, taskCallBack);
    }

    public void getTeam(ResponseCallback<List<Team>> responseCallback) {
        apiTaskRepository.getTeams(responseCallback);
    }

    public void getteam(ResponseCallback<List<Team>> responseCallback) {
        apiTaskRepository.getteam(responseCallback);
    }

    public void getRole(ResponseCallback<List<Role>> responseCallback) {
        apiTaskRepository.getRole(responseCallback);
    }

    public void getCheckList(String taskId, ResponseCallback<List<CheckList>> responseCallback) {
        apiTaskRepository.getCheckList(taskId, responseCallback);
    }

    public void creatCheckList(String taskId, RequestCheckList checkList, ResponseCallback<CheckList> responseCallback) {
        apiTaskRepository.creatCheckList(taskId, checkList, responseCallback);
    }

    public void deletCheckList(String taskId, int checkListId, ResponseCallback<CheckList> responseCallback) {
        apiTaskRepository.deletCheckList(taskId, checkListId, responseCallback);
    }

    public void toggleCheclist(String taskId, int checkListId, ResponseCallback<CheckList> responseCallback) {
        apiTaskRepository.toggleCheckList(taskId, checkListId, responseCallback);
    }

    public void getTaskActivity(String taskId, ResponseCallback<List<TaskActivity>> responseCallback) {
        apiTaskRepository.getTaskActivity(taskId, responseCallback);
    }

    public void getAttachment(String taskId, ResponseCallback<List<Attachement>> responseCallback) {
        apiTaskRepository.getAttachement(taskId, responseCallback);
    }

    public void uploadAttachment(String taskid, File file, ResponseCallback<Attachement> responseCallback) {
        apiTaskRepository.uploadAttachment(taskid, file, responseCallback);
    }

    public void deletAttachement(String taskID, int attachementId, ResponseCallback<Attachement> responseCallback) {
        apiTaskRepository.deleteAttachement(taskID, attachementId, responseCallback);
    }

    public void updateStatus(String taskId, TransitionRequest request, ResponseCallback<Task> responseCallback) {
        apiTaskRepository.UpdateStatus(taskId, request, responseCallback);
    }
}
