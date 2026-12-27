package com.example.taskmanagement.team;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.factory.ViewModelFactory;
import com.example.taskmanagement.task.Team;
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.R;
import com.example.taskmanagement.user.AuthRepository;
import com.example.taskmanagement.user.AuthViewModel;
import com.example.taskmanagement.user.User;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.databinding.FragmentAddTeamBinding;

import java.util.ArrayList;
import java.util.List;

public class AddTeamFragment extends Fragment {

FragmentAddTeamBinding binding;
AuthViewModel authViewModel;
TeamViewModel teamViewModel;
int departmentID,leadId;
List<TeamDepartment>teamDepartments=new ArrayList<>();
List<User>userList=new ArrayList<>();
List<Integer>integerList=new ArrayList<>();
int id,selectedLeadId,selectedDepartID;
List<Integer>selectedIDs=new ArrayList<>();

CustomMaterialDialogues materialDialogues;
Team team;
    String dialogueMessage;
    public AddTeamFragment() {
        // Required empty public constructor
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        ViewModelFactory viewModelFactory=new ViewModelFactory();
        teamViewModel=new ViewModelProvider(this,viewModelFactory).get(TeamViewModel.class);
        teamDepartments=teamViewModel.departments;
        binding=FragmentAddTeamBinding.inflate(inflater,container,false);
        authViewModel=new AuthViewModel(new AuthRepository());


        materialDialogues=new CustomMaterialDialogues(getContext());
        team=new Team();
        binding.setTeam(team);
        Bundle bundle=getArguments();
        if (bundle!=null){
      //      String teamName=bundle.getString("name");
        //    String teamDiscrip=bundle.getString("discription");
team.setName(bundle.getString("name"));
team.setDescription(bundle.getString("discription"));
            selectedDepartID=bundle.getInt("departmentID");
            selectedLeadId=bundle.getInt("leadId");
            id=bundle.getInt("teamId");
            selectedIDs=bundle.getIntegerArrayList("membersId");
          //  binding.teamname.setText(teamName);
           // binding.discription.setText(teamDiscrip);

        }
        authViewModel.getCurrentUser(new ApiResponseCallback<List<User>>() {
            @Override
            public void onSuccess(List<User> data, String message) {
                userList.clear();
                userList.addAll(data);
                ArrayAdapter<User>userArrayAdapter=new ArrayAdapter<>(requireContext(), R.layout.dropdown,
                        userList);
                binding.teamleadSpinner.setAdapter(userArrayAdapter);
                binding.customUsers.setUsers(
                        userList
                );
                binding.customUsers.setSelectedUserIds(selectedIDs);
                for (User user:userList){
                    if (user.getId()==selectedLeadId){
                        binding.teamleadSpinner.setText(user.getName(),false);
                    }
                }
            }

            @Override
            public void onError(String message) {

            }
        });




teamViewModel.getDepartment(new ApiResponseCallback<List<TeamDepartment>>() {
    @Override
    public void onSuccess(List<TeamDepartment> data, String message) {
        teamDepartments.clear();
        teamDepartments.addAll(data);
        ArrayAdapter<TeamDepartment>arrayAdapter=new ArrayAdapter<>(requireContext(),R.layout.dropdown,teamDepartments);
        binding.departmentSpinner.setAdapter(arrayAdapter);
        for (TeamDepartment department:teamDepartments){
            if (department.getId()==selectedDepartID){
                binding.departmentSpinner.setText(department.getName(),false);
            }
        }
    }

    @Override
    public void onError(String message) {
materialDialogues.ErrorDialogue(message);
    }
});


if (id!=0){
    binding.savebtn.setText("Update");
}
        binding.savebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name=team.getName();
                String discription=team.getDescription();
//String name=binding.teamname.getEditableText().toString();
//String discription=binding.discription.getEditableText().toString();
String department=binding.departmentSpinner.getEditableText().toString();
for (TeamDepartment item:teamDepartments){
    if (item.getName().equalsIgnoreCase(department.trim())){
        departmentID=item.getId();
        break;
    }
}
integerList=binding.customUsers.getSelectedUserIds();
                Log.d("TEAM_MEMBERS", "Selected Members: " + integerList);


String leadid=binding.teamleadSpinner.getEditableText().toString();
for (User user:userList){
    if (user.getName().equals(leadid)){
        leadId= user.getId();
        break;
    }
}
TeamRequest team=new TeamRequest();
team.setDepartment_id(departmentID);
team.setName(name);
team.setLead_user_id(leadId);
team.setDescription(discription);
team.setMember_ids(integerList);

                if (id!=0){
                    dialogueMessage="Are you sure you want to update your team?";

                }else {
                    dialogueMessage="Are you sure you want to create this team?";
                }
materialDialogues.confirmationDialogue(dialogueMessage,yes->{
    if (id!=0){
        materialDialogues.LoadingDailogue();
        teamViewModel.updateTeam(id, team, new ResponseCallback<Team>() {

            @Override
            public void onSuccess(Team data, String message) {
                materialDialogues.DialogueDismiss();
                Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
                requireActivity().getSupportFragmentManager().popBackStack();
            }

            @Override
            public void onError(String message) {
                materialDialogues.DialogueDismiss();
                materialDialogues.ErrorDialogue(message);
            }
        });
    }
    else {
        materialDialogues.LoadingDailogue();

        teamViewModel.creatTeam(team, new ResponseCallback<Team>() {
            @Override
            public void onSuccess(Team data, String message) {
                materialDialogues.DialogueDismiss();
                Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
                requireActivity().getSupportFragmentManager().popBackStack();
            }

            @Override
            public void onError(String message) {
                materialDialogues.ErrorDialogue(message);
                materialDialogues.DialogueDismiss();
                Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
            }
        });
    }
},no->{

});



            }
        });

        return binding.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (id!=0){
            ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.updateTeam));
        }else {
            ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.Creat_New_Team_Squad));
        }

    }
}