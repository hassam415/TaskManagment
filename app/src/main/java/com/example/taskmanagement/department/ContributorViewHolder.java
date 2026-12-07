package com.example.taskmanagement.department;

import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.databinding.ItemContributorBinding;

public class ContributorViewHolder extends RecyclerView.ViewHolder {
    public ItemContributorBinding binding;
    public ContributorViewHolder(ItemContributorBinding binding) {
        super(binding.getRoot());
        this.binding=binding;
    }
}
