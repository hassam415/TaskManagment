package com.example.taskmanagement.project;

import static android.content.ContentValues.TAG;

import android.app.DatePickerDialog;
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
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.R;
import com.example.taskmanagement.factory.ViewModelFactory;
import com.example.taskmanagement.task.ApiTaskRepository;
import com.example.taskmanagement.task.ApiTaskViewModel;
import com.example.taskmanagement.task.Team;
import com.example.taskmanagement.user.AuthRepository;
import com.example.taskmanagement.user.AuthViewModel;
import com.example.taskmanagement.user.User;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.databinding.FragmentAddProjectBinding;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;


public class AddProjectFragment extends Fragment {
FragmentAddProjectBinding binding;
ApiTaskViewModel apiTaskViewModel;
AuthViewModel authViewModel;
String selectedDate,Due_Date;
List<Team>teamList=new ArrayList<>();
List<User> userList=new ArrayList<>();
Integer teamid=null;
Integer leadId=null;
    List<Integer>integerList=new ArrayList<>();
    List<Project>projects=new ArrayList<>();
    ProjectViewModel projectViewModel;
    String selectedStatus;
    int selectedTeam,selectedLead,projectId;
    List<Integer>selectedIds=new ArrayList<>();
    CustomMaterialDialogues materialDialogues;
    String dialogueMessage;
    Project project;
    public AddProjectFragment() {
        // Required empty public constructor
    }






    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
binding=FragmentAddProjectBinding.inflate(inflater,container,false);
ViewModelFactory viewModelFactory=new ViewModelFactory();
authViewModel=new ViewModelProvider(this,viewModelFactory).get(AuthViewModel.class);
apiTaskViewModel=new ApiTaskViewModel(new ApiTaskRepository());
        userList=authViewModel.users;
 materialDialogues=new CustomMaterialDialogues(getContext());
projectViewModel=new ProjectViewModel(new ProjectRepository());
        binding.startDate.setFocusable(false);
        binding.startDate.setClickable(true);

        binding.endDate.setFocusable(false);
        binding.endDate.setClickable(true);
        project=new Project();
        binding.setProject(project);

        Bundle bundle=getArguments();
        if (bundle!=null){
            project.setName(bundle.getString("name"));
            project.setDescription(bundle.getString("discription"));
            project.setKey(bundle.getString("key"));
            project.setStart_date(bundle.getString("startDate"));
            project.setTarget_end_date(bundle.getString("endDate"));
           // String selectedName=bundle.getString("name");
           // binding.name.setText(selectedName);
           // String selectedDiscp=bundle.getString("discription");
           // binding.discrpt.setText(selectedDiscp);
            selectedStatus=bundle.getString("status");
            Log.d(TAG, "onCreateView: "+selectedStatus);

selectedTeam=bundle.getInt("team");
selectedLead=bundle.getInt("projectLead");
           // String firstDate=bundle.getString("startDate");
           // binding.startDate.setText(firstDate);
           // String lastDate=bundle.getString("endDate");
           // binding.endDate.setText(lastDate);
           // String kye=bundle.getString("key");
           // binding.key.setText(kye);
selectedIds=bundle.getIntegerArrayList("assigness");
projectId=bundle.getInt("projectId");

        }
binding.startDate.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        openDatePicker(true);
    }
});
binding.endDate.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        openDatePicker(false);
    }
});
String[] statusLabels={

        "Planned",
        "Active",
        "On Hold",
        "Completed",
        "Archived"
};
String[] statusValues={
        "planned",
        "active",
        "on_hold",
        "completed",
        "archived"

};
        ArrayAdapter<String>arrayAdapter=new ArrayAdapter<>(requireContext(), R.layout.dropdown,statusLabels);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.statusSpinner.setAdapter(arrayAdapter);
        binding.statusSpinner.post(() -> {
binding.statusSpinner.setListSelection(0);
            binding.statusSpinner.setText(selectedStatus,false);
        }
    );

        apiTaskViewModel.getteam(new ResponseCallback<List<Team>>() {
            @Override
            public void onSuccess(List<Team> data, String message) {
                teamList.clear();
                teamList.addAll(data);
                ArrayAdapter<Team>teamArrayAdapter=new ArrayAdapter<>(requireContext(),R.layout.dropdown,teamList);
                binding.teamSpinner.setAdapter(teamArrayAdapter);
                for (Team team :teamList){
                    if (team.getId()==selectedTeam){
                        binding.teamSpinner.setText(team.getName(),false);
                    }
                }

            }

            @Override
            public void onError(String message) {
                materialDialogues.ErrorDialogue(message);
            }
        });
        authViewModel.getCurrentUser(new ApiResponseCallback<List<User>>() {
            @Override
            public void onSuccess(List<User> data, String message) {
                userList.clear();
                userList.addAll(data);
                ArrayAdapter<User>userArrayAdapter=new ArrayAdapter<>(requireContext(),R.layout.dropdown,
                        userList);
                binding.projectSpinner.setAdapter(userArrayAdapter);
                binding.customteam.setUsers(userList);
                binding.customteam.setSelectedUserIds(selectedIds);
                for (User user:userList){
                    if (user.getId()==selectedLead){
                        binding.projectSpinner.setText(user.getName(),false);
                    }
                }
            }

            @Override
            public void onError(String message) {

            }
        }) ;


        if (projectId!=0){
            binding.saveBtn.setText("Update");
        }
binding.saveBtn.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
        String name=project.getName();
        String key =project.getKey();
        String discript=project.getDescription();
      //  String name = binding.name.getEditableText().toString();
       // String key = binding.key.getEditableText().toString().trim().toUpperCase();
       // String discript = binding.discrpt.getEditableText().toString();
        String team = binding.teamSpinner.getEditableText().toString();
        String selectedStatus = binding.statusSpinner.getText().toString();
        integerList= binding.customteam.getSelectedUserIds();

        Log.d("PROJECT_MEMBERS", "Selected Member IDs: " + integerList);
        int position = arrayAdapter.getPosition(selectedStatus);

        if (position == -1) {
            Toast.makeText(getContext(), "Please select status", Toast.LENGTH_SHORT).show();
            return;
        }

        String value = statusValues[position];

        Log.d("PROJECT_STATUS", "Selected Label: " + selectedStatus);
        Log.d("PROJECT_STATUS", "Selected Value: " + value);

        for (Team team1 : teamList) {
            if (team1.getName().equals(team)) {
                teamid = team1.getId();
                break;
            }

        }
        String lead = binding.projectSpinner.getEditableText().toString();
        for (User user : userList) {
            if (user.getName().equals(lead)) {
                leadId = user.getId();
                break;
            }

        }
        ProjectRequest project = new ProjectRequest();
        project.setName(name);
        project.setKey(key);
        project.setDescription(discript);
        project.setStart_date(selectedDate);
        project.setTarget_end_date(Due_Date);
        if (leadId==null){
            Toast.makeText(getContext(), "Select Lead Team", Toast.LENGTH_SHORT).show();
        }else {
            project.setLead_user_id(leadId);
        }

        if (teamid!=null){
            project.setTeam_id(teamid);
        }

        project.setStatus(value);
        project.setMember_ids(integerList);
if (projectId!=0){
    dialogueMessage="Are you sure you want to update  project?";

}else {
    dialogueMessage="Are you sure you want to create this project?";
}


        materialDialogues.confirmationDialogue(dialogueMessage,yes->{
            if (projectId!=0){
                materialDialogues.LoadingDailogue();
                projectViewModel.updateProject(projectId, project, new ApiResponseCallback<Project>() {
                    @Override
                    public void onSuccess(Project data, String message) {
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
            }else {
                materialDialogues.LoadingDailogue();
                projectViewModel.creatProject(project, new ApiResponseCallback<Project>() {
                    @Override
                    public void onSuccess(Project data, String message) {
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
        },no->{


        });


    }
});
        return binding.getRoot();
    }
    private void openDatePicker(boolean isStartDate) {
        Calendar calendar = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                requireContext(),
                (datePicker, year, month, day) -> {
                    String date = String.format(
                            Locale.US,
                            "%04d-%02d-%02d",
                            year, month + 1, day
                    );

                    if (isStartDate) {
                        selectedDate = date;
                        binding.startDate.setText(date);
                    } else {
                        Due_Date = date;
                        binding.endDate.setText(date);
                    }

                    Log.d("TASK_DATE", "Start date = " + selectedDate);
                    Log.d("TASK_DATE", "Due date = " + Due_Date);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        dialog.show();
    }
    @Override
    public void onResume() {
        super.onResume();
if (projectId!=0){

    ((AdminActivity) requireActivity())
            .setToolbarText(getResources().getString(R.string.updateProject));
}else {

    ((AdminActivity) requireActivity())
            .setToolbarText(getResources().getString(R.string.Create_New_Project));
}
    }
}