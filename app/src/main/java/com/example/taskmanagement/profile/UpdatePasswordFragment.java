package com.example.taskmanagement.profile;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.LoginActivity;
import com.example.taskmanagement.R;
import com.example.taskmanagement.api.ApiSesson;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.customClasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentUpdatePasswordBinding;
import com.example.taskmanagement.databinding.FragmentUpdateProfileBinding;
import com.example.taskmanagement.user.AuthRepository;
import com.example.taskmanagement.user.AuthViewModel;
import com.example.taskmanagement.user.PasswordReq;
import com.example.taskmanagement.user.User;


public class UpdatePasswordFragment extends Fragment {

FragmentUpdatePasswordBinding  binding;

AuthViewModel authViewModel;
CustomMaterialDialogues materialDialogues;
    public UpdatePasswordFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding=FragmentUpdatePasswordBinding.inflate(inflater,container,false);
        authViewModel=new AuthViewModel(new AuthRepository());
        materialDialogues=new CustomMaterialDialogues(getContext());
       binding.updateBtn.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               String oldPassword=binding.currentpassword.getText().toString();
               String newpassword=binding.newpassword.getText().toString();
               String confrimPassword=binding.confirmPassword.getText().toString();
               if (oldPassword.isEmpty()){
                   Toast.makeText(getContext(), "Current password is not entered", Toast.LENGTH_SHORT).show();
                   return;
               }
               if (newpassword.isEmpty()){
                   Toast.makeText(getContext(), "Enter new password", Toast.LENGTH_SHORT).show();
               }
               if (confrimPassword.isEmpty()){
                   Toast.makeText(getContext(), "enter confirm password", Toast.LENGTH_SHORT).show();
                   return;
               }

               if (!newpassword.equals(confrimPassword)){
                   Toast.makeText(getContext(), "Password does not match ", Toast.LENGTH_SHORT).show();
                   return;
               }


                   PasswordReq passwordReq=new PasswordReq();
passwordReq.setCurrent_password(oldPassword);
passwordReq.setPassword(newpassword);
passwordReq.setPassword_confirmation(confrimPassword);

    materialDialogues.confirmationDialogue("Are you sure you want to update password",yes->{
        materialDialogues.LoadingDailogue();
        authViewModel.updatePassword(passwordReq, new ApiResponseCallback<User>() {
            @Override
            public void onSuccess(User data, String message) {
                materialDialogues.DialogueDismiss();
                ApiSesson.clearSession(getContext());
                Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
                Intent intent=new Intent(requireActivity(), LoginActivity.class);
                startActivity(intent);
            }

            @Override
            public void onError(String message) {
                materialDialogues.DialogueDismiss();
                materialDialogues.ErrorDialogue(message);
            }
        });
    },no->{

    });



               }
       });
        // Inflate the layout for this fragment
        return binding.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();
        ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.updatePassword));
    }
}