package com.example.taskmanagement;

import androidx.lifecycle.ViewModel;

import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.task.Task;
import com.example.taskmanagement.task.TaskActivity;
import com.google.firebase.Timestamp;

import java.util.List;

public class TaskViewModel extends ViewModel {
    TaskRepository taskRepository;

    public TaskViewModel(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public void saveData(String title , String discription,String status,String category,String periority, List<String >selecteduser, List<String>images, ResponseCallback<Task> responseCallback){
        taskRepository.saveDate(title,discription,status,category,periority,selecteduser,images,responseCallback);
    }
    public void getTask(ResponseCallback<List<Task>> responseCallback){
        taskRepository.getTask(responseCallback);
    }
    public void getSingleTask(String id,ResponseCallback<Task>responseCallback ){
        taskRepository.getSingleTask(id,responseCallback);
    }
    public void removeuser(String id,ResponseCallback responseCallback){
        taskRepository.removeuser(id ,responseCallback);
    }
    public void getTaskCount(String id,ResponseCallback responseCallback){
        taskRepository.getUserTaskCount(id,responseCallback);
    }
    public void getSingleUserTask(String id,ResponseCallback<List<Task>> responseCallback){
        taskRepository.getSingleUserTask(id ,responseCallback);
    }
    public void getTaskActivity(String id,ResponseCallback<List<TaskActivity>> responseCallback){
        taskRepository.getTaskActivity(id, responseCallback);

    }
    public void updateStatus(String taskId,String status,ResponseCallback responseCallback){
        taskRepository.updateStatus(taskId,status,responseCallback);
    }
    public void getTaskByStatus(String status,ResponseCallback<List<Task>>responseCallback){
        taskRepository.getTaskByStatus(status,responseCallback);
    }
    public void getSingleTaskByStatus(String id,String status,ResponseCallback<Task>responseCallback){
        taskRepository.getSingleTaskByStatus(id,status,responseCallback);
    }
    public void getTaskByFilter(String status,String category,String periority,Timestamp fromDate,Timestamp toDate,ResponseCallback<List<Task>> responseCallback){
        taskRepository.setTaskByFilter(status,category,periority,fromDate,toDate,responseCallback);
    }
    public void updateCategory(String taskId,String category,ResponseCallback<Category>responseCallback){
        taskRepository.updateCategory(taskId,category,responseCallback);
    }
    public void updatePeriority(String taskId,String periority,ResponseCallback<Periority>responseCallback){
        taskRepository.updatePeriority(taskId,periority,responseCallback);
    }
}
