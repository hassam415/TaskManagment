package com.example.taskmanagement.kanbanBoard;

import android.view.View;

import com.example.taskmanagement.MyBaseFragment;
import com.example.taskmanagement.R;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customClasses.CustomMaterialDialogues;
import com.example.taskmanagement.dashboard.DashboardRepository;
import com.example.taskmanagement.dashboard.DashboardViewModel;
import com.example.taskmanagement.databinding.FragmentKanbanBinding;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;


public class KanbanFragment extends MyBaseFragment {
FragmentKanbanBinding binding;
List<KanbanColum>kanbanColums=new ArrayList<>();
ViewerPageAdapter pageAdapter;
DashboardViewModel dashboardViewModel;
CustomMaterialDialogues materialDialogues;
String status;

    public KanbanFragment() {
        // Required empty public constructor
    }


    @Override
    public int getFragmentLayout() {
        return R.layout.fragment_kanban;
    }


    @Override
    public void initializeChildView(View view) {
        binding=FragmentKanbanBinding.bind(view);
    dashboardViewModel=new DashboardViewModel(new DashboardRepository(getContext()));
materialDialogues=new CustomMaterialDialogues(getContext());

          loadStatus();


    }

    private void loadStatus() {
        dashboardViewModel.getKanBanData(new ResponseCallback<List<KanbanColum>>() {
            @Override
            public void onSuccess(List<KanbanColum> data, String message) {
                kanbanColums.clear();

kanbanColums.addAll(data);
                pageAdapter=new ViewerPageAdapter(requireActivity(),kanbanColums);
                binding.viewerPager.setAdapter(pageAdapter);
                pageAdapter.notifyDataSetChanged();

                new TabLayoutMediator(binding.tablayout,binding.viewerPager,((tab, position) -> {
                    KanbanColum kanbanColum=kanbanColums.get(position);
                    tab.setText(kanbanColum.getLabel());
                    status= kanbanColum.getStatus();

                })).attach();
            }

            @Override
            public void onError(String message) {
                materialDialogues.ErrorDialogue(message);
            }
        });


    }
}
