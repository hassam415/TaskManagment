package com.example.taskmanagement.task;

import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.taskmanagement.MyBaseActivity;
import com.example.taskmanagement.TaskDetailAdapter;
import com.example.taskmanagement.TaskRepository;
import com.example.taskmanagement.TaskViewModel;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.ActivityTaskHistoryBinding;

import java.util.ArrayList;
import java.util.List;

public class TaskHistoryActivity extends MyBaseActivity {
ActivityTaskHistoryBinding binding;
TaskhistoryAdapter taskhistoryAdapter;
List<TaskActivity>taskActivities=new ArrayList<>();
TaskViewModel taskViewModel;
List<Task>taskList=new ArrayList<>();
    TaskDetailAdapter taskDetailAdapter;
ApiTaskViewModel apiTaskViewModel;
CustomMaterialDialogues materialDialogues;
    @Override
    public String gettoolbartitle() {

        return "Task Activity";
    }

    @Override
    public View getView() {
        binding=ActivityTaskHistoryBinding.inflate(getLayoutInflater());
        binding.taskhistoryrecyler.setHasFixedSize(true);
        binding.taskhistoryrecyler.setLayoutManager(new LinearLayoutManager(this));
        taskhistoryAdapter=new TaskhistoryAdapter(this,taskActivities);
        binding.taskhistoryrecyler.setAdapter(taskhistoryAdapter);
      //  binding.taskrecyler.setLayoutManager(new LinearLayoutManager(this));
      //  binding.taskrecyler.setHasFixedSize(true);
        taskDetailAdapter =new TaskDetailAdapter(this,taskList);
        apiTaskViewModel=new ApiTaskViewModel(new ApiTaskRepository());
      //  binding.taskrecyler.setAdapter(taskDetailAdapter);
        taskViewModel =new TaskViewModel(new TaskRepository());
        materialDialogues=new CustomMaterialDialogues(this);
        String id=getIntent().getStringExtra("Activityid");
        if (id!=null){
            materialDialogues.LoadingDailogue();
            apiTaskViewModel.getTaskActivity(id, new ResponseCallback<List<TaskActivity>>() {
                @Override
                public void onSuccess(List<TaskActivity> data, String message) {
                    materialDialogues.DialogueDismiss();
                    taskActivities.addAll(data);
                    taskhistoryAdapter.notifyDataSetChanged();
                }

                @Override
                public void onError(String message) {
                    materialDialogues.ErrorDialogue(message);
                    materialDialogues.DialogueDismiss();
                }
            });
          //  taskViewModel.getTaskActivity(id, new ResponseCallback<List<TaskActivity>>() {
            //    @Override
              //  public void onSuccess(List<TaskActivity> data, String message) {

                //    taskActivities.clear();

                  //  Collections.sort(data, (a, b) ->b.getTime_stamp().compareTo(a.getTime_stamp())
                  //  );
                  //  taskActivities.addAll(data);
                  //  taskhistoryAdapter.notifyDataSetChanged();
              //  }

                //@Override
               // public void onError(String message) {

               // }
           // });
          //  taskViewModel.getSingleTask(id, new ResponseCallback<Task>() {
            //    @Override
              //  public void onSuccess(Task data, String message) {
                //    taskList.clear();
                  //  taskList.add(data);
                  //  taskDetailAdapter.notifyDataSetChanged();
              //  }

               // @Override
               // public void onError(String message) {

               // }
           // });
        }
        return binding.getRoot();
    }
}