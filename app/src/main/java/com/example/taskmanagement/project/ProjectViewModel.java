package com.example.taskmanagement.project;

import com.example.taskmanagement.task.Task;
import com.example.taskmanagement.calendar.Calendar;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.report.Report;

import java.util.List;

public class ProjectViewModel {

    public ProjectRepository projectRepository;

    public ProjectViewModel(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }
    public void getProjectList(ResponseCallback<List<Project>>responseCallback ){
        projectRepository.getProjectList(responseCallback);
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
