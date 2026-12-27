package com.example.taskmanagement.department;

import androidx.databinding.Observable;
import androidx.databinding.ObservableList;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.MyBaseFragment;
import com.example.taskmanagement.R;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.factory.ViewModelFactory;
import com.example.taskmanagement.team.TeamDepartment;
import com.example.taskmanagement.team.TeamRepository;
import com.example.taskmanagement.team.TeamViewModel;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentDepartmentBinding;

import java.util.ArrayList;
import java.util.List;


public class DepartmentFragment extends MyBaseFragment {
FragmentDepartmentBinding binding;
TeamViewModel teamViewModel;
List<TeamDepartment>teamDepartments;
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
        ViewModelFactory viewModelFactory=new ViewModelFactory();
        teamViewModel=new ViewModelProvider(this,viewModelFactory).get(TeamViewModel.class);
binding.departmentList.setHasFixedSize(true);
        binding.departmentList.setLayoutManager(new LinearLayoutManager(getContext()));
        teamDepartments=teamViewModel.departments;
        departmentAdapter=new DepartmentAdapter(getContext(),teamDepartments,this);
        binding.departmentList.setAdapter(departmentAdapter);
        ImageView filterBtn=requireActivity().findViewById(R.id.filterBtn);
        filterBtn.setVisibility(View.GONE);
        materialDialogues=new CustomMaterialDialogues(getContext());

teamViewModel.isLoading.addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() {
    @Override
    public void onPropertyChanged(Observable sender, int propertyId) {
        if (Boolean.TRUE.equals(teamViewModel.isLoading.get())){
            showProgressBar();
        }else {
            hideProgressBar();
        }
    }
});
teamViewModel.departments.addOnListChangedCallback(new ObservableList.OnListChangedCallback() {
    @Override
    public void onChanged(ObservableList sender) {
        departmentAdapter.notifyDataSetChanged();
    }

    @Override
    public void onItemRangeChanged(ObservableList sender, int positionStart, int itemCount) {
        departmentAdapter.notifyDataSetChanged();
    }

    @Override
    public void onItemRangeInserted(ObservableList sender, int positionStart, int itemCount) {
        departmentAdapter.notifyDataSetChanged();
    }

    @Override
    public void onItemRangeMoved(ObservableList sender, int fromPosition, int toPosition, int itemCount) {
        departmentAdapter.notifyDataSetChanged();
    }

    @Override
    public void onItemRangeRemoved(ObservableList sender, int positionStart, int itemCount) {
        departmentAdapter.notifyDataSetChanged();
    }
});
if (teamDepartments.isEmpty()){
    teamViewModel.getDepartment(new ApiResponseCallback<List<TeamDepartment>>() {
        @Override
        public void onSuccess(List<TeamDepartment> data, String message) {
            Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
            showListMessage(data);
            hideListErrorMessage();
        }

        @Override
        public void onError(String message) {
ShowListErorMessage(message);
        }
    });
}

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
        getParentFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new AddDepartmentFragment()).addToBackStack(null).commit();
    }
});

    }

    @Override
    public void onResume() {
        super.onResume();
        ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.department));
    }

}