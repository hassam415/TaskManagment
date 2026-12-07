package com.example.taskmanagement;

import android.os.Bundle;
import android.util.Log;
import android.view.View;

import com.example.taskmanagement.databinding.ActivityTaskdetailBinding;
import com.example.taskmanagement.task.TaskListFragment;

public class TaskdetailActivity extends MyBaseActivity {

    ActivityTaskdetailBinding binding;


    @Override
    public String gettoolbartitle() {
        return "Task List";
    }

    @Override
    public View getView() {
        binding = ActivityTaskdetailBinding.inflate(getLayoutInflater());


        return binding.getRoot();
    }

    @Override
    protected void onViewCreated() {
        super.onViewCreated();
        String getStatus = getIntent().getStringExtra("status");
        Log.d("STATUS_CHECK", "Activity received = [" + getStatus + "]");
        Bundle bundle = new Bundle();
        bundle.putString("status", getStatus);
        TaskListFragment fragment = new TaskListFragment();
        fragment.setArguments(bundle);
        getSupportFragmentManager().beginTransaction().replace(binding.fragmentContainer.getId(), fragment).commit();
    }
}