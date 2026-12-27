package com.example.taskmanagement.project;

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
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentProjectBinding;
import com.example.taskmanagement.factory.ViewModelFactory;

import java.util.ArrayList;
import java.util.List;


public class ProjectFragment extends MyBaseFragment {
FragmentProjectBinding binding;
ProjectAdapter projectAdapter;
ProjectViewModel projectViewModel;
List<Project>projects;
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
        ViewModelFactory viewModelFactory=new ViewModelFactory();
        projectViewModel= new ViewModelProvider(this,viewModelFactory).get(ProjectViewModel.class);
        binding.projectRecyler.setLayoutManager(new LinearLayoutManager(getContext()));
        projects=projectViewModel.projects;
        projectAdapter=new ProjectAdapter(getContext(),projects,this);
        binding.projectRecyler.setAdapter(projectAdapter);
         materialDialogues=new CustomMaterialDialogues(getContext());

        ImageView filterBtn=requireActivity().findViewById(R.id.filterBtn);
        filterBtn.setVisibility(View.GONE);
        projectViewModel.isLoading.addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() {
            @Override
            public void onPropertyChanged(Observable sender, int propertyId) {
                if (Boolean.TRUE.equals(projectViewModel.isLoading.get())) {
                    showProgressBar();
                } else {
                    hideProgressBar();
                }
            }
        });
        projectViewModel.projects.addOnListChangedCallback(new ObservableList.OnListChangedCallback() {
            @Override
            public void onChanged(ObservableList sender) {
                projectAdapter.notifyDataSetChanged();
            }

            @Override
            public void onItemRangeChanged(ObservableList sender, int positionStart, int itemCount) {
                projectAdapter.notifyDataSetChanged();
            }

            @Override
            public void onItemRangeInserted(ObservableList sender, int positionStart, int itemCount) {
                projectAdapter.notifyDataSetChanged();
            }

            @Override
            public void onItemRangeMoved(ObservableList sender, int fromPosition, int toPosition, int itemCount) {
                projectAdapter.notifyDataSetChanged();
            }

            @Override
            public void onItemRangeRemoved(ObservableList sender, int positionStart, int itemCount) {
                projectAdapter.notifyDataSetChanged();
            }
        });

if (projects.isEmpty()){
    projectViewModel.getProjectList(new ApiResponseCallback<List<Project>>() {
        @Override
        public void onSuccess(List<Project> data, String message) {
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
         //{
        //    @Override
         //   public void onSuccess(List<Project> data, String message) {
          //      hideProgressBar();
           //     projects.clear();
            //    projects.addAll(data);
             //   projectAdapter.notifyDataSetChanged();
              //  showListMessage(projects);
              //  Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();

           // }

           // @Override
           // public void onError(String message) {
            //    ShowListErorMessage(message);
             //   hideProgressBar();

           // }
       // });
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
getParentFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new AddProjectFragment()).addToBackStack(null).commit();

            }
        });

    }
    @Override
    public void onResume() {
        super.onResume();
        ((AdminActivity) requireActivity())
                .setToolbarText(getResources().getString(R.string.Projects_Workspace));
    }



}