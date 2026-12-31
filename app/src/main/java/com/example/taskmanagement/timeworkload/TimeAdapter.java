package com.example.taskmanagement.timeworkload;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.databinding.TimeItemsBinding;

import java.util.List;

public class TimeAdapter extends RecyclerView.Adapter<TimeViewHolder> {
    Context context;
    List<TimeLogs> timeLogsList;

    public TimeAdapter(Context context, List<TimeLogs> timeLogsList) {
        this.context = context;
        this.timeLogsList = timeLogsList;
    }

    @NonNull
    @Override
    public TimeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater=LayoutInflater.from(context);
        TimeItemsBinding binding=TimeItemsBinding.inflate(inflater,parent,false);
        return new TimeViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TimeViewHolder holder, int position) {
TimeLogs timeLogs=timeLogsList.get(position);
holder.binding.setTimeLogs(timeLogs);

    }

    @Override
    public int getItemCount() {
        return timeLogsList.size();
    }
}
