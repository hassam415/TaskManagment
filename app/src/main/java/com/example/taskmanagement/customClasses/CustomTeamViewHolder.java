package com.example.taskmanagement.customClasses;

import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.databinding.TeamItemBinding;

public class CustomTeamViewHolder extends RecyclerView.ViewHolder {
    TeamItemBinding binding;
    public CustomTeamViewHolder(TeamItemBinding binding) {
        super(binding.getRoot());
        this.binding=binding;
    }
}
