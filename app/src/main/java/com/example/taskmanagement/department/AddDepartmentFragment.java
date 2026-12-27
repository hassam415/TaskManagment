package com.example.taskmanagement.department;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.R;
import com.example.taskmanagement.team.TeamDepartment;
import com.example.taskmanagement.team.TeamRepository;
import com.example.taskmanagement.team.TeamViewModel;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.databinding.FragmentAddDepartmentBinding;

import java.util.ArrayList;
import java.util.List;


public class AddDepartmentFragment extends Fragment {
FragmentAddDepartmentBinding binding;
TeamViewModel teamViewModel;
CustomMaterialDialogues materialDialogues;
List<TeamDepartment>teamDepartments=new ArrayList<>();
TeamDepartment department;
int Id;
    String dialogueMessage;
    public AddDepartmentFragment() {
        // Required empty public constructor
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding=FragmentAddDepartmentBinding.inflate(inflater,container,false);
        teamViewModel=new TeamViewModel(new TeamRepository());
        materialDialogues=new CustomMaterialDialogues(getContext());
        department=new TeamDepartment();
        binding.setDeparment(department);
Bundle bundle=getArguments();
if (bundle!=null){
    Id=bundle.getInt("id");
   // String nam=bundle.getString("name");
   // String discrip=bundle.getString("discription");
    department.setName(bundle.getString("name"));
    department.setDescription(bundle.getString("discription"));
  //  binding.title.getEditText().setText(nam);
   // binding.discription.getEditText().setText(discrip);

}
if (Id!=0){
    binding.creatbtn.setText("Update");
}
       binding.creatbtn.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               String titl=department.getName();
               String discrip=department.getDescription();
               //String titl=binding.title.getEditText().getText().toString();
               //String discrip=binding.discription.getEditText().getText().toString();
               DepartmentReq departmentReq=new DepartmentReq();
               departmentReq.setName(titl);
               departmentReq.setDescription(discrip);
               if (Id!=0){
                   dialogueMessage="Are you sure you want to update your department?";

               }else {
                   dialogueMessage="Are you sure you want to create this department?";
               }
               materialDialogues.confirmationDialogue(dialogueMessage,yes->{
                   materialDialogues.LoadingDailogue();
                   if (Id!=0){
                       teamViewModel.updateDepartment(Id, departmentReq, new ResponseCallback<TeamDepartment>() {
                           @Override
                           public void onSuccess(TeamDepartment data, String message) {
                               materialDialogues.DialogueDismiss();
                               teamDepartments.add(data);
                               Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
                               requireActivity().getSupportFragmentManager().popBackStack();


                           }

                           @Override
                           public void onError(String message) {
                               materialDialogues.DialogueDismiss();

                           }
                       });
                   }else {
                       teamViewModel.creatDepartment(departmentReq, new ResponseCallback<TeamDepartment>() {
                           @Override
                           public void onSuccess(TeamDepartment data, String message) {
                               materialDialogues.DialogueDismiss();
                               teamDepartments.add(data);
                               Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
                               requireActivity().getSupportFragmentManager().popBackStack();
                           }

                           @Override
                           public void onError(String message) {
                               materialDialogues.ErrorDialogue(message);
                               materialDialogues.DialogueDismiss();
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
        if (Id!=0){
            ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.updateDepartment));
        }else {
            ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.creatDepart));
        }
    }
}