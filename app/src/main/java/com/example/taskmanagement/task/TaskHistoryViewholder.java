package com.example.taskmanagement.task;

import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.databinding.HistoryItemBinding;

public class TaskHistoryViewholder extends RecyclerView.ViewHolder {
    public HistoryItemBinding binding;
    public TaskHistoryViewholder(HistoryItemBinding binding) {
        super(binding.getRoot());
        this.binding=binding;
    }
}
