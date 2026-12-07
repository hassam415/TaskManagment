package com.example.taskmanagement.department;

import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.databinding.DepartmentItemBinding;

public class DepartmentViewHolder extends RecyclerView.ViewHolder {
    DepartmentItemBinding binding ;
    public DepartmentViewHolder(DepartmentItemBinding binding) {
        super(binding.getRoot());
        this.binding=binding;
    }
}
