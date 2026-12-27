package com.example.taskmanagement.project;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModel;

import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.task.Task;
import com.example.taskmanagement.calendar.Calendar;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.report.Report;

import java.util.List;

public class ProjectViewModel extends ViewModel {

    public ProjectRepository projectRepository;
public ObservableArrayList<Project>projects=new ObservableArrayList<>();
    public ObservableField<Boolean> isLoading=new ObservableField<Boolean>();
    public ProjectViewModel(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }
    public void getProjectList(ResponseCallback<List<Project>> callback){
        isLoading.set(true);
        projectRepository.getProjectList(new ApiResponseCallback<List<Project>>() {
            @Override
            public void onSuccess(List<Project> data, String message) {
                projects.clear();
                projects.addAll(data);
                isLoading.set(false);
                callback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
                callback.onError(message);
                isLoading.set(false);
            }
        });
    }
    public void creatProject(ProjectRequest project, ResponseCallback<Project>responseCallback){
        projectRepository.createProject(project,responseCallback);
    }
    public void deleteProject(int id,ResponseCallback<Project> responseCallback){
        projectRepository.deleteProject(id,responseCallback);
    }
    public void updateProject(int id,ProjectRequest projectRequest,ResponseCallback<Project>responseCallback){
        projectRepository.updateProject(id, projectRequest, responseCallback);
    }
    public void getCalenderList( String month ,ResponseCallback<Calendar>responseCallback){
        projectRepository.getCalender(month,responseCallback);
    }
    public void getCalenderTask(String date,String dateType,ResponseCallback<List<Task>> responseCallback){
        projectRepository.getCalenderTask(date,dateType,responseCallback);
    }
    public void getReport(ResponseCallback<Report>responseCallback){
        projectRepository.getReport(responseCallback);
    }
    public void getFilterReport(String datePreset,String startDate,String endDate,int teamId,ResponseCallback<Report>responseCallback){
        projectRepository.getFilterReport(datePreset,startDate,endDate,teamId,responseCallback);
    }
}
