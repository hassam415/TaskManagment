package com.example.taskmanagement.notification;

import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.databinding.NotificationItemBinding;

public class NotificationViewHolder extends RecyclerView.ViewHolder {
    public NotificationItemBinding binding;
    public NotificationViewHolder(NotificationItemBinding binding) {
        super(binding.getRoot());
        this.binding=binding;
    }
}
