package com.example.taskmanagement.team;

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
import com.example.taskmanagement.task.Team;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentTeamBinding;

import java.util.ArrayList;
import java.util.List;


public class TeamFragment extends MyBaseFragment {

FragmentTeamBinding binding;
TeamViewModel teamViewModel;
TeamAdapter teamAdapter;
List<Team>teamList;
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
        ViewModelFactory viewModelFactory=new ViewModelFactory();
        teamViewModel=new ViewModelProvider(this,viewModelFactory).get(TeamViewModel.class);
        teamList=teamViewModel.teams;
        binding.teamRecyler.setHasFixedSize(true);
        binding.teamRecyler.setLayoutManager(new LinearLayoutManager(getContext()));
        teamAdapter=new TeamAdapter(getContext(),teamList,this);
        materialDialogues=new CustomMaterialDialogues(getContext());
        binding.teamRecyler.setAdapter(teamAdapter);
        CustomMaterialDialogues materialDialogues=new CustomMaterialDialogues(getContext());
        ImageView filterBtn=requireActivity().findViewById(R.id.filterBtn);
        filterBtn.setVisibility(View.GONE);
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
     teamViewModel.teams.addOnListChangedCallback(new ObservableList.OnListChangedCallback() {
         @Override
         public void onChanged(ObservableList sender) {
             teamAdapter.notifyDataSetChanged();
         }

         @Override
         public void onItemRangeChanged(ObservableList sender, int positionStart, int itemCount) {
             teamAdapter.notifyDataSetChanged();
         }

         @Override
         public void onItemRangeInserted(ObservableList sender, int positionStart, int itemCount) {
             teamAdapter.notifyDataSetChanged();
         }

         @Override
         public void onItemRangeMoved(ObservableList sender, int fromPosition, int toPosition, int itemCount) {
             teamAdapter.notifyDataSetChanged();
         }

         @Override
         public void onItemRangeRemoved(ObservableList sender, int positionStart, int itemCount) {
             teamAdapter.notifyDataSetChanged();
         }
     });
     if (teamList.isEmpty()){
         teamViewModel.getTeamList(new ApiResponseCallback<List<Team>>() {
             @Override
             public void onSuccess(List<Team> data, String message) {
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
                getParentFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new AddTeamFragment()).addToBackStack(null).commit();
            }
        });

    }

    @Override
    public void onResume() {
        super.onResume();

            ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.Team_Operational_Squads));

    }


}