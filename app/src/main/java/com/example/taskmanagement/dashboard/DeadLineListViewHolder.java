package com.example.taskmanagement.dashboard;

import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.databinding.MilstoneItmeBinding;

public class DeadLineListViewHolder extends RecyclerView.ViewHolder {
    MilstoneItmeBinding binding;
    public DeadLineListViewHolder(MilstoneItmeBinding binding) {
        super(binding.getRoot());
        this.binding=binding;
    }
}
