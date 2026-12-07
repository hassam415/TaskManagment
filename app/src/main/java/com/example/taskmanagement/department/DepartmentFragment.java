package com.example.taskmanagement.department;

import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.MyBaseFragment;
import com.example.taskmanagement.R;
import com.example.taskmanagement.team.TeamDepartment;
import com.example.taskmanagement.team.TeamRepository;
import com.example.taskmanagement.team.TeamViewModel;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customClasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentDepartmentBinding;

import java.util.ArrayList;
import java.util.List;


public class DepartmentFragment extends MyBaseFragment {
FragmentDepartmentBinding binding;
TeamViewModel teamViewModel;
List<TeamDepartment>teamDepartments=new ArrayList<>();
DepartmentAdapter departmentAdapter;
CustomMaterialDialogues materialDialogues;
    public DepartmentFragment() {
        // Required empty public constructor
    }


    @Override
    public int getFragmentLayout() {
        return R.layout.fragment_department;
    }

    @Override
    public void initializeChildView(View view) {
binding=FragmentDepartmentBinding.bind(view);
binding.departmentList.setHasFixedSize(true);
        binding.departmentList.setLayoutManager(new LinearLayoutManager(getContext()));
        departmentAdapter=new DepartmentAdapter(getContext(),teamDepartments,this);
        binding.departmentList.setAdapter(departmentAdapter);
        ImageView filterBtn=requireActivity().findViewById(R.id.filterBtn);
        filterBtn.setVisibility(View.GONE);
        materialDialogues=new CustomMaterialDialogues(getContext());
teamViewModel=new TeamViewModel(new TeamRepository());
showProgressBar();
teamViewModel.getDepartment(new ResponseCallback<List<TeamDepartment>>() {
    @Override
    public void onSuccess(List<TeamDepartment> data, String message) {
        hideProgressBar();
        teamDepartments.clear();
        teamDepartments.addAll(data);
        departmentAdapter.notifyDataSetChanged();
        showListMessage(teamDepartments);
    }

    @Override
    public void onError(String message) {
ShowListErorMessage(message);
    }
});
departmentAdapter.setOnDeletBtnClick(new DepartmentAdapter.OnDeletBtnClick() {
    @Override
    public void OnClick(int DepartmentId, int position) {
        materialDialogues.confirmationDialogue("Are you sure you want to delete this item?",yes->{
            showProgressBar();
            teamViewModel.deleteDepartment(DepartmentId, new ResponseCallback<TeamDepartment>() {
                @Override
                public void onSuccess(TeamDepartment data, String message) {
                    hideProgressBar();
                    teamDepartments.remove(position);
                    departmentAdapter.notifyItemRemoved(position);
                    Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
                    showListMessage(teamDepartments);
                }

                @Override
                public void onError(String message) {
hideProgressBar();
                }
            });
        },no->{

        });

    }
});
binding.addbtn.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        getParentFragmentManager().beginTransaction().hide(DepartmentFragment.this).add(R.id.fragmentContainer,new AddDepartmentFragment()).addToBackStack(null).commit();
    }
});

    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden){
            ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.department));
        }
    }
}