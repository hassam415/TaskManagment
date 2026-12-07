package com.example.taskmanagement.team;

import androidx.recyclerview.widget.LinearLayoutManager;

import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.MyBaseFragment;
import com.example.taskmanagement.R;
import com.example.taskmanagement.task.Team;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customClasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentTeamBinding;

import java.util.ArrayList;
import java.util.List;


public class TeamFragment extends MyBaseFragment {

FragmentTeamBinding binding;
TeamViewModel teamViewModel;
TeamAdapter teamAdapter;
List<Team>teamList=new ArrayList<>();
CustomMaterialDialogues materialDialogues;

    public TeamFragment() {
        // Required empty public constructor
    }


    @Override
    public int getFragmentLayout() {
        return R.layout.fragment_team;
    }


    @Override
    public void initializeChildView(View view) {
        // Inflate the layout for this fragment
        binding=FragmentTeamBinding.bind(view);
        teamViewModel=new TeamViewModel(new TeamRepository());
        binding.teamRecyler.setHasFixedSize(true);
        binding.teamRecyler.setLayoutManager(new LinearLayoutManager(getContext()));
        teamAdapter=new TeamAdapter(getContext(),teamList,this);
        materialDialogues=new CustomMaterialDialogues(getContext());
        binding.teamRecyler.setAdapter(teamAdapter);
        CustomMaterialDialogues materialDialogues=new CustomMaterialDialogues(getContext());
        ImageView filterBtn=requireActivity().findViewById(R.id.filterBtn);
        filterBtn.setVisibility(View.GONE);
        showProgressBar();
        teamViewModel.getTeamList(new ResponseCallback<List<Team>>() {
            @Override
            public void onSuccess(List<Team> data, String message) {
                hideProgressBar();
                teamList.clear();
                teamList.addAll(data);
                teamAdapter.notifyDataSetChanged();
                showListMessage(teamList);
            }

            @Override
            public void onError(String message) {
                ShowListErorMessage(message);
                hideProgressBar();
            }
        });
        teamAdapter.setOnDeletBtnClick(new TeamAdapter.OnDeletBtnClick() {
            @Override
            public void onClick(int id, int position) {
                materialDialogues.confirmationDialogue("Are you sure you want to delete this item?",yes->{
                    teamViewModel.deletTeam(id, new ResponseCallback<Team>() {
                        @Override
                        public void onSuccess(Team data, String message) {

                            teamList.remove(position);
                            Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
                            teamAdapter.notifyItemRemoved(position);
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
        binding.teamAddBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getParentFragmentManager().beginTransaction().hide(TeamFragment.this).add(R.id.fragmentContainer,new AddTeamFragment()).addToBackStack(null).commit();
            }
        });

    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden){
            ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.Team_Operational_Squads));
        }
    }

}