package com.example.taskmanagement.notification;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.databinding.NotificationItemBinding;

import java.util.List;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationViewHolder> {
    Context context;
    List<Notification_Entity> notificationEntityList;
    OnNotificationClick onNotificationClick;

    public void setOnNotificationClick(OnNotificationClick onNotificationClick) {
        this.onNotificationClick = onNotificationClick;
    }

    public NotificationAdapter(Context context, List<Notification_Entity> notificationEntityList) {
        this.context = context;
        this.notificationEntityList = notificationEntityList;
    }

    public interface OnNotificationClick {
        void OnClick(Notification_Entity notificationEntity);
    }

    @NonNull
    @Override
    public NotificationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        NotificationItemBinding binding = NotificationItemBinding.inflate(inflater, parent, false);
        return new NotificationViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull NotificationViewHolder holder, int position) {
        Notification_Entity notificationEntity = notificationEntityList.get(position);
        holder.binding.time.setText(String.valueOf(notificationEntity.getReceviedAt()));
        holder.binding.title.setText(notificationEntity.getTitle());
        holder.binding.deiscription.setText(notificationEntity.getBody());
        if (notificationEntity.isRead()) {
            holder.binding.getRoot().setBackgroundColor(Color.WHITE);
            holder.binding.dot.setVisibility(View.GONE);
        } else {
            holder.binding.getRoot().setBackgroundColor(Color.parseColor("#E3F2FD"));
            holder.binding.dot.setVisibility(View.VISIBLE);
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                if (notificationEntity != null) {
                    onNotificationClick.OnClick(notificationEntity);
                }

            }
        });

    }

    @Override
    public int getItemCount() {
        return notificationEntityList.size();
    }
}
