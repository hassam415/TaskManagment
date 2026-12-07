package com.example.taskmanagement.project;

import com.example.taskmanagement.task.Task;
import com.example.taskmanagement.api.ApiClient;
import com.example.taskmanagement.api.ApiService;
import com.example.taskmanagement.calendar.Calendar;
import com.example.taskmanagement.calendar.CalenderTask;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.report.Report;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProjectRepository {
    private ApiService apiService;

    public ProjectRepository() {
        apiService = ApiClient.getRetrofit().create(ApiService.class);
    }

    public void getProjectList(ResponseCallback<List<Project>> responseCallback) {
        apiService.getProject().enqueue(new ApiResponseCallback<List<Project>>() {
            @Override
            public void onSuccess(List<Project> data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void createProject(ProjectRequest requestProject, ResponseCallback<Project> responseCallback) {
        apiService.creatProject(requestProject).enqueue(new ApiResponseCallback<Project>() {
            @Override
            public void onSuccess(Project data, String message) {
                responseCallback.onSuccess(data,message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void deleteProject(int id, ResponseCallback<Project> responseCallback) {
        apiService.deleteProject(id).enqueue(new ApiResponseCallback<Project>() {
            @Override
            public void onSuccess(Project data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void updateProject(int id, ProjectRequest projectRequest, ResponseCallback<Project> responseCallback) {
        apiService.updateProject(id, projectRequest).enqueue(new ApiResponseCallback<Project>() {
            @Override
            public void onSuccess(Project data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void getCalender(String month, ResponseCallback<Calendar> responseCallback) {
        apiService.getCalender(month).enqueue(new ApiResponseCallback<Calendar>() {
            @Override
            public void onSuccess(Calendar data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void getCalenderTask(String date, String dateType, ResponseCallback<List<Task>> responseCallback) {
        apiService.getCalenderTasks(date, dateType).enqueue(new Callback<CalenderTask>() {
            @Override
            public void onResponse(Call<CalenderTask> call, Response<CalenderTask> response) {
                responseCallback.onSuccess(response.body().getData(), "Success");
            }

            @Override
            public void onFailure(Call<CalenderTask> call, Throwable throwable) {
                responseCallback.onError(throwable.getMessage());
            }
        });
    }

    public void getReport(ResponseCallback<Report> responseCallback) {
        apiService.getReport().enqueue(new ApiResponseCallback<Report>() {
            @Override
            public void onSuccess(Report data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void getFilterReport(String datepreset, String startDate, String endDate, int teamId, ResponseCallback<Report> responseCallback) {
        apiService.getfilterReport(datepreset, startDate, endDate, teamId).enqueue(new ApiResponseCallback<Report>() {
            @Override
            public void onSuccess(Report data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }
}
