package com.example.taskmanagement.timeworkload;

import androidx.lifecycle.ViewModel;

import com.example.taskmanagement.callback.ResponseCallback;

public class TimelogViewModel extends ViewModel {
    public TimelogRepository timelogRepository;

    public TimelogViewModel(TimelogRepository timelogRepository) {
        this.timelogRepository = timelogRepository;
    }
    public void getTimeLogs(
            String taskId,
            ResponseCallback<TimeLogResponse> callback) {

        timelogRepository.getTimeLog(taskId, callback);
    }


    public void startTime(
            String taskId,
            StartTimerRequest request,
            ResponseCallback<ActiveTime> callback) {

        timelogRepository.startTime(taskId, request, callback);
    }


    public void stopTime(
            String taskId,
            StopTimeRequest request,
            ResponseCallback<TimeLogs> callback) {

        timelogRepository.stopTime(taskId, request, callback);
    }


    public void createManualTime(
            String taskId,
            ManualTimeLogRequest request,
            ResponseCallback<TimeLogs> callback) {

        timelogRepository.creatManualTime(taskId, request, callback);
    }


    public void deleteTimeLog(
            String taskId,
            int timeLogId,
            ResponseCallback<DeletTimeLog> callback) {

        timelogRepository.deletTime( timeLogId,taskId, callback);
    }
}
