package com.example.taskmanagement.team;

import com.example.taskmanagement.task.Team;
import com.example.taskmanagement.api.ApiClient;
import com.example.taskmanagement.api.ApiService;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.department.DepartmentReq;

import java.util.List;

public class TeamRepository {
    ApiService apiService;

    public TeamRepository() {
        apiService = ApiClient.getRetrofit().create(ApiService.class);
    }

    public void TeamList(ResponseCallback<List<Team>> responseCallback) {
        apiService.getTeamList().enqueue(new ApiResponseCallback<List<Team>>() {
            @Override
            public void onSuccess(List<Team> data, String message) {
                responseCallback.onSuccess(data,message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });

    }

    public void creatTeam(TeamRequest teamRequest, ResponseCallback<Team> responseCallback) {
        apiService.creatTeam(teamRequest).enqueue(new ApiResponseCallback<Team>() {
            @Override
            public void onSuccess(Team data, String message) {
                responseCallback.onSuccess(data,message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });

    }

    public void getDepartment(ResponseCallback<List<TeamDepartment>> responseCallback) {
        apiService.getDepartment().enqueue(new ApiResponseCallback<List<TeamDepartment>>() {
            @Override
            public void onSuccess(List<TeamDepartment> data, String message) {
                responseCallback.onSuccess(data,message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void deletTeam(int id, ResponseCallback<Team> responseCallback) {
        apiService.deletTeam(id).enqueue(new ApiResponseCallback<Team>() {
            @Override
            public void onSuccess(Team data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void updateTeam(int id, TeamRequest
                                   teamRequest,
                           ResponseCallback<Team> responseCallback) {
        apiService.updateTeam(id, teamRequest).enqueue(new ApiResponseCallback<Team>() {
            @Override
            public void onSuccess(Team data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void creatDepartment(DepartmentReq departmentReq, ResponseCallback<TeamDepartment> responseCallback) {
        apiService.creatDepartment(departmentReq).enqueue(new ApiResponseCallback<TeamDepartment>() {
            @Override
            public void onSuccess(TeamDepartment data, String message) {
                responseCallback.onSuccess(data,message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void deletDepartment(int id, ResponseCallback<TeamDepartment> responseCallback) {
        apiService.deletDeparment(id).enqueue(new ApiResponseCallback<TeamDepartment>() {
            @Override
            public void onSuccess(TeamDepartment data, String message) {
                responseCallback.onSuccess(data,message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void updateDepartment(int id, DepartmentReq departmentReq, ResponseCallback<TeamDepartment> responseCallback) {
        apiService.updateDepartment(id, departmentReq).enqueue(new ApiResponseCallback<TeamDepartment>() {
            @Override
            public void onSuccess(TeamDepartment data, String message) {
                responseCallback.onSuccess(data,message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }
}
