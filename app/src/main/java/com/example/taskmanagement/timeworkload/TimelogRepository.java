package com.example.taskmanagement.timeworkload;

import com.example.taskmanagement.api.ApiClient;
import com.example.taskmanagement.api.ApiService;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.callback.ResponseCallback;

import java.util.List;

public class TimelogRepository {
    private final ApiService apiService;

    public TimelogRepository() {
        apiService= ApiClient.getRetrofit().create(ApiService.class);
    }
    public void getTimeLog(String taskid, ResponseCallback<TimeLogResponse> responseCallback){
        apiService.getTimeLogs(taskid).enqueue(new ApiResponseCallback<TimeLogResponse>() {
            @Override
            public void onSuccess(TimeLogResponse data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }
    public void startTime(String task_Id,StartTimerRequest startTimerRequest,ResponseCallback<ActiveTime> responseCallback){
        apiService.startTime(task_Id,startTimerRequest).enqueue(new ApiResponseCallback<ActiveTime>() {
            @Override
            public void onSuccess(ActiveTime data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }
    public void stopTime(String task_id,StopTimeRequest stopTimeRequest,ResponseCallback<TimeLogs >responseCallback){
        apiService.stopTime(task_id, stopTimeRequest).enqueue(new ApiResponseCallback<TimeLogs>() {
            @Override
            public void onSuccess(TimeLogs data, String message) {
                responseCallback.onSuccess(data,message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }
    public void creatManualTime(String task_id,ManualTimeLogRequest manualTimeLogRequest,ResponseCallback<TimeLogs>responseCallback){
        apiService.creatManualTime(task_id, manualTimeLogRequest).enqueue(new ApiResponseCallback<TimeLogs>() {
            @Override
            public void onSuccess(TimeLogs data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }
    public void deletTime(int timelog,String task_id,ResponseCallback<DeletTimeLog> responseCallback){
        apiService.deleteTimeLog(timelog, task_id).enqueue(new ApiResponseCallback<DeletTimeLog>() {
            @Override
            public void onSuccess(DeletTimeLog data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }
}
