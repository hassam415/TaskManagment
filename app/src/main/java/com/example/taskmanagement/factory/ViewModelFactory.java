package com.example.taskmanagement.factory;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.taskmanagement.project.ProjectRepository;
import com.example.taskmanagement.project.ProjectViewModel;
import com.example.taskmanagement.task.ApiTaskRepository;
import com.example.taskmanagement.task.ApiTaskViewModel;
import com.example.taskmanagement.team.TeamRepository;
import com.example.taskmanagement.team.TeamViewModel;
import com.example.taskmanagement.timeworkload.TimelogRepository;
import com.example.taskmanagement.timeworkload.TimelogViewModel;
import com.example.taskmanagement.user.AuthRepository;
import com.example.taskmanagement.user.AuthViewModel;

public class ViewModelFactory implements ViewModelProvider.Factory {

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {

        if (modelClass.isAssignableFrom(AuthViewModel.class)) {
            return (T) new AuthViewModel(new AuthRepository());
        } else if (modelClass.isAssignableFrom(ApiTaskViewModel.class)) {
            return (T) new ApiTaskViewModel(new ApiTaskRepository());
        } else if (modelClass.isAssignableFrom(ProjectViewModel.class)) {
            return (T) new ProjectViewModel(new ProjectRepository());
        }else if (modelClass.isAssignableFrom(AuthViewModel.class)) {
            return (T) new AuthViewModel(new AuthRepository());
        }else if (modelClass.isAssignableFrom(TeamViewModel.class)) {
            return (T) new TeamViewModel(new TeamRepository());
        }else if (modelClass.isAssignableFrom(TimelogViewModel.class)) {
            return (T) new TimelogViewModel(new TimelogRepository());
        }


        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}