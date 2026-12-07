package com.example.taskmanagement.project;

import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.databinding.ProjectItemBinding;

public class ProjectViewHolder extends RecyclerView.ViewHolder {
    ProjectItemBinding binding;
    public ProjectViewHolder(ProjectItemBinding binding) {
        super(binding.getRoot());
        this.binding=binding;
    }
}
