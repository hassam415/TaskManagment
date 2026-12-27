package com.example.taskmanagement.department;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.R;
import com.example.taskmanagement.team.TeamDepartment;
import com.example.taskmanagement.databinding.DepartmentItemBinding;

import java.util.List;

public class DepartmentAdapter extends RecyclerView.Adapter<DepartmentViewHolder> {
    Context context;
    List<TeamDepartment>teamDepartments;
OnDeletBtnClick onDeletBtnClick;
Fragment currentFragment;

    public void setOnDeletBtnClick(OnDeletBtnClick onDeletBtnClick) {
        this.onDeletBtnClick = onDeletBtnClick;
    }

    public DepartmentAdapter(Context context, List<TeamDepartment> teamDepartments, Fragment currentFragment) {
        this.context = context;
        this.teamDepartments = teamDepartments;
        this.currentFragment = currentFragment;
    }

    interface OnDeletBtnClick{
        void OnClick(int DepartmentId,int position);
 }
    @NonNull
    @Override
    public DepartmentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater=LayoutInflater.from(context);
        DepartmentItemBinding binding=DepartmentItemBinding.inflate(inflater,parent,false);
        return new DepartmentViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull DepartmentViewHolder holder, int position) {
TeamDepartment department=teamDepartments.get(position);
holder.binding.setDepartment(department);
//holder.binding.departmentName.setText(department.getName());
//holder.binding.createdDate.setText(department.getFormatted_created_at());
//if (department.getDescription()!=null){
  //  holder.binding.departmentDescription.setVisibility(View.VISIBLE);
   // holder.binding.departmentDescription.setText(department.getDescription());
//}else {
 //   holder.binding.departmentDescription.setVisibility(View.GONE);
//}

//holder.binding.teamCount.setText(String.valueOf(department.getTeams_count())+"Team");
holder.binding.optionBtn.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        PopupMenu menu=new PopupMenu(context,holder.binding.optionBtn);
        menu.getMenuInflater().inflate(R.menu.task_update,menu.getMenu());
        if (context instanceof FragmentActivity) {

            FragmentActivity activity = (FragmentActivity) context;

            FragmentManager fragmentManager =
                    activity.getSupportFragmentManager();
            menu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    if (item.getItemId() == R.id.delete) {
                        onDeletBtnClick.OnClick(department.getId(), position);
                    }
                    if (item.getItemId() == R.id.update) {
                        AddDepartmentFragment fragment = new AddDepartmentFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("name", department.getName());
                        bundle.putString("discription", department.getDescription());
                        bundle.putInt("id", department.getId());
                        fragment.setArguments(bundle);
                        fragmentManager.beginTransaction().hide(currentFragment).add(R.id.fragmentContainer,fragment).addToBackStack(null).commit();
                    }
                    return true;
                }
            });
        }
menu.show();
    }
});
    }

    @Override
    public int getItemCount() {
        return teamDepartments.size();
    }
}
