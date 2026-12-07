package com.example.taskmanagement.project;

import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.MyBaseFragment;
import com.example.taskmanagement.R;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customClasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentProjectBinding;

import java.util.ArrayList;
import java.util.List;


public class ProjectFragment extends MyBaseFragment {
FragmentProjectBinding binding;
ProjectAdapter projectAdapter;
ProjectViewModel projectViewModel;
List<Project>projects=new ArrayList<>();
CustomMaterialDialogues materialDialogues;
    public ProjectFragment() {
        // Required empty public constructor
    }


    @Override
    public int getFragmentLayout() {
        return R.layout.fragment_project;
    }


    @Override
    public void initializeChildView(View view) {
        // Inflate the layout for this fragment
        binding=FragmentProjectBinding.bind(view);
        binding.projectRecyler.setHasFixedSize(true);
        binding.projectRecyler.setLayoutManager(new LinearLayoutManager(getContext()));
        projectAdapter=new ProjectAdapter(getContext(),projects,this);
        binding.projectRecyler.setAdapter(projectAdapter);
         materialDialogues=new CustomMaterialDialogues(getContext());
        projectViewModel=new ProjectViewModel(new ProjectRepository());
        ImageView filterBtn=requireActivity().findViewById(R.id.filterBtn);
        filterBtn.setVisibility(View.GONE);
showProgressBar();
        projectViewModel.getProjectList(new ResponseCallback<List<Project>>() {
            @Override
            public void onSuccess(List<Project> data, String message) {
                hideProgressBar();
                projects.clear();
                projects.addAll(data);
                projectAdapter.notifyDataSetChanged();
                showListMessage(projects);
                Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();

            }

            @Override
            public void onError(String message) {
                ShowListErorMessage(message);
                hideProgressBar();

            }
        });
        projectAdapter.setOnDeletBtnClick(new ProjectAdapter.OnDeletBtnClick() {
            @Override
            public void OnClick(int Id, int position) {
                materialDialogues.confirmationDialogue("Are you sure you want to delete this item?",yes->{
                    projectViewModel.deleteProject(Id, new ResponseCallback<Project>() {
                        @Override
                        public void onSuccess(Project data, String message) {
                            projects.remove(position);
                            projectAdapter.notifyItemRemoved(position);
                            Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onError(String message) {
                            materialDialogues.ErrorDialogue(message);
                        }
                    });
                },no->{

                });

            }
        });

        binding.projectBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
getParentFragmentManager().beginTransaction().hide(ProjectFragment.this).add(R.id.fragmentContainer,new AddProjectFragment()).addToBackStack(null).commit();

            }
        });

    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden){
            ((AdminActivity) requireActivity())
                    .setToolbarText(getResources().getString(R.string.Projects_Workspace));
        }
    }


}