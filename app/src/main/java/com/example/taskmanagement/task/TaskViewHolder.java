package com.example.taskmanagement.task;

import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.databinding.TaskItemBinding;

public class TaskViewHolder extends RecyclerView.ViewHolder {
   TaskItemBinding binding;
    public TaskViewHolder(TaskItemBinding binding) {
        super(binding.getRoot());
        this.binding=binding;
    }
}
