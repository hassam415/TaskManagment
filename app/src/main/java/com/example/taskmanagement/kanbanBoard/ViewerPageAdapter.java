package com.example.taskmanagement.kanbanBoard;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.util.List;

public class ViewerPageAdapter extends FragmentStateAdapter {
    List<KanbanColum> kanbanColums;
    public ViewerPageAdapter(@NonNull FragmentActivity fragmentActivity,
                             List<KanbanColum> kanbanColumns) {
        super(fragmentActivity);
        this.kanbanColums = kanbanColumns;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        String coloums=kanbanColums.get(position).getStatus();
        return KanbanTaskFragment.newInstance(coloums);
    }

    @Override
    public int getItemCount() {
        return kanbanColums.size();
    }
}
