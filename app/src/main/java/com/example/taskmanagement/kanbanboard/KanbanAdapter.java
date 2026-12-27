package com.example.taskmanagement.kanbanboard;

import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.R;
import com.example.taskmanagement.databinding.KanbanItemBinding;
import com.example.taskmanagement.task.TaskDisplayFragment;

import java.util.List;

public class KanbanAdapter extends RecyclerView.Adapter<KanBanViewHolder> {
    Context context;
    List<KanbanTask>kanbanTasks;
OnItemClick onItemClick;
FragmentManager fragmentManager;
Fragment currentFragment;

    public void setOnItemClick(OnItemClick onItemClick) {
        this.onItemClick = onItemClick;
    }

    public KanbanAdapter(Context context, List<KanbanTask> kanbanTasks) {
        this.context = context;
        this.kanbanTasks = kanbanTasks;
        if (context instanceof FragmentActivity) {
            FragmentActivity activity = (FragmentActivity) context;
            fragmentManager = activity.getSupportFragmentManager();
        }
    }
    public interface OnItemClick {
        void onClick(int id,int position);
    }

    @NonNull
    @Override
    public KanBanViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater=LayoutInflater.from(context);
        KanbanItemBinding binding=KanbanItemBinding.inflate(inflater,parent,false);
        return new KanBanViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull KanBanViewHolder holder, int position) {
KanbanTask task=kanbanTasks.get(position);
holder.binding.setKanban(task);
//holder.binding.title.setText(task.getTitle());
//holder.binding.taskreference.setText(task.getReference_code());
  //      Log.d("KANBAN", "Binding task: " + task.getTitle());
//holder.binding.duedate.setText(task.getFormatted_due_date());
//if (task.getTeam()!=null){
 //   holder.binding.team.setText(task.getTeam().getName());
//}else {
  //  holder.binding.team.setText("No Team");
//}

//holder.binding.priority.setText(task.getPriority().getLabel());
holder.itemView.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {

        Bundle taskBundle = new Bundle();
        taskBundle.putString("Id",task.getId());

        TaskDisplayFragment fragment = new TaskDisplayFragment();
        fragment.setArguments(taskBundle);

        fragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit();
    }
});
    }


    @Override
    public int getItemCount() {
        return kanbanTasks.size();
    }
}
