package com.example.taskmanagement.kanbanBoard;

import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.View;

import com.example.taskmanagement.MyBaseFragment;
import com.example.taskmanagement.R;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customClasses.CustomMaterialDialogues;
import com.example.taskmanagement.dashboard.DashboardRepository;
import com.example.taskmanagement.dashboard.DashboardViewModel;
import com.example.taskmanagement.databinding.FragmentKanbanTaskBinding;

import java.util.ArrayList;
import java.util.List;

public class KanbanTaskFragment extends MyBaseFragment {
FragmentKanbanTaskBinding binding;
String status;
DashboardViewModel dashboardViewModel;
List<KanbanTask>kanbanTasks=new ArrayList<>();
KanbanAdapter kanbanAdapter;
CustomMaterialDialogues materialDialogues;

    public KanbanTaskFragment() {
        // Required empty public constructor
    }
    public static KanbanTaskFragment newInstance(String status) {

        KanbanTaskFragment fragment = new KanbanTaskFragment();

        Bundle bundle = new Bundle();
        bundle.putString("status", status);

        fragment.setArguments(bundle);

        return fragment;
    }


    @Override
    public int getFragmentLayout() {
        return R.layout.fragment_kanban_task;
    }



    @Override
    public void initializeChildView(View view) {
        binding=FragmentKanbanTaskBinding.bind(view);
        dashboardViewModel=new DashboardViewModel(new DashboardRepository(getContext()));
        binding.kanbanList.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.kanbanList.setHasFixedSize(true);
        materialDialogues=new CustomMaterialDialogues(getContext());
        kanbanAdapter=new KanbanAdapter(getContext(),kanbanTasks);
        binding.kanbanList.setAdapter(kanbanAdapter);
        // Inflate the layout for this fragment
if (getArguments()!=null){
    status=getArguments().getString("status");
}
loadTask();




    }

    private void loadTask() {


        showProgressBar();
        dashboardViewModel.getTaskByStatus(status, new ResponseCallback<List<KanbanTask>>() {
            @Override
            public void onSuccess(List<KanbanTask> data, String message) {

                if (data.size()!=0){
                    hideProgressBar();
                    kanbanTasks.clear();
                    kanbanTasks.addAll(data);
                    kanbanAdapter.notifyDataSetChanged();
                }
                else {
                    hideProgressBar();
                    showListMessage(kanbanTasks);
                }


            }

            @Override
            public void onError(String message) {
                ShowListErorMessage(message);
            }
        });
    }

}