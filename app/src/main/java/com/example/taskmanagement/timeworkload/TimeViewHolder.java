package com.example.taskmanagement.timeworkload;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.databinding.TimeItemsBinding;

public class TimeViewHolder extends RecyclerView.ViewHolder {
    public TimeItemsBinding binding;
    public TimeViewHolder(TimeItemsBinding binding) {
        super(binding.getRoot());
        this.binding=binding;
    }
}
