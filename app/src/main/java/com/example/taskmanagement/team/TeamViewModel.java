package com.example.taskmanagement.team;

import android.view.View;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModel;

import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.task.Team;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.department.DepartmentReq;

import java.util.List;

public class TeamViewModel extends ViewModel {
    TeamRepository teamRepository;
    public ObservableArrayList<Team>teams=new ObservableArrayList<>();
    public ObservableField<Boolean>isLoading=new ObservableField<>();
    public ObservableArrayList<TeamDepartment>departments=new ObservableArrayList<>();
    public TeamViewModel(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }
    public void getTeamList(ResponseCallback<List<Team>>callback) {
        isLoading.set(true);
        teamRepository.TeamList(new ApiResponseCallback<List<Team>>() {
            @Override
            public void onSuccess(List<Team> data, String message) {
                teams.clear();
                teams.addAll(data);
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
    public void creatTeam(TeamRequest teamRequest, ResponseCallback<Team>responseCallback){
        teamRepository.creatTeam(teamRequest,responseCallback);
    }
    public void getDepartment(ResponseCallback<List<TeamDepartment>>callback){
        isLoading.set(true);
        teamRepository.getDepartment(new ApiResponseCallback<List<TeamDepartment>>() {
            @Override
            public void onSuccess(List<TeamDepartment> data, String message) {
                departments.clear();
                departments.addAll(data);
                isLoading.set(false);
                callback.onSuccess(data, message);

            }

            @Override
            public void onError(String message) {
                isLoading.set(false);
                callback.onError(message);
            }
        });
    }
    public void deletTeam(int id,ResponseCallback<Team>responseCallback){
        teamRepository.deletTeam(id, responseCallback);
    }
    public void updateTeam(int id,TeamRequest teamRequest,ResponseCallback<Team>responseCallback){
        teamRepository.updateTeam(id,teamRequest,responseCallback);
    }
    public void creatDepartment(DepartmentReq departmentReq, ResponseCallback<TeamDepartment>responseCallback){
        teamRepository.creatDepartment(departmentReq,responseCallback);
    }
    public void deleteDepartment(int id,ResponseCallback<TeamDepartment>responseCallback){
        teamRepository.deletDepartment(id,responseCallback);
    }
    public void updateDepartment(int id,DepartmentReq departmentReq,ResponseCallback<TeamDepartment>responseCallback){
        teamRepository.updateDepartment(id, departmentReq, responseCallback);
    }
}
