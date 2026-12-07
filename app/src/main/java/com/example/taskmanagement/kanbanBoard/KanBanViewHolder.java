package com.example.taskmanagement.kanbanBoard;

import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.databinding.KanbanItemBinding;

public class KanBanViewHolder extends RecyclerView.ViewHolder {
    KanbanItemBinding binding;
    public KanBanViewHolder(KanbanItemBinding binding) {
        super(binding.getRoot());
        this.binding=binding;
    }
}
