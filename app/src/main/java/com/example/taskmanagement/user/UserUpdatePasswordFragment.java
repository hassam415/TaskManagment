package com.example.taskmanagement.user;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.R;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.customClasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentUserUpdatePasswordBinding;


public class UserUpdatePasswordFragment extends Fragment {
AuthViewModel authViewModel;
int id;
CustomMaterialDialogues materialDialogues;
    FragmentUserUpdatePasswordBinding binding;
    public UserUpdatePasswordFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding=FragmentUserUpdatePasswordBinding.inflate(inflater,container,false);
        materialDialogues=new CustomMaterialDialogues(getContext());
        authViewModel=new AuthViewModel(new AuthRepository());
        Bundle bundle=getArguments();
        if (bundle!=null){
            id=bundle.getInt("id");

        }
        binding.updateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newPassword=binding.newpassword.getText().toString();
                String confmPassword=binding.confirmPassword.getText().toString();
                if (newPassword==null){
                    Toast.makeText(getContext(), "Field is empty", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (confmPassword==null){
                    Toast.makeText(getContext(), "Field is empty", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (!newPassword.equals(confmPassword)){
                    Toast.makeText(getContext(), "password doesnt match ", Toast.LENGTH_SHORT).show();
                    return;
                }
                PasswordRequest passwordRequest=new PasswordRequest();
                passwordRequest.setPassword(newPassword);
                passwordRequest.setPassword_confirmation(confmPassword);
                materialDialogues.confirmationDialogue("Are you sure you want to update password",yes->{
                    materialDialogues.LoadingDailogue();
                    authViewModel.adminUpdatePassword(id, passwordRequest, new ApiResponseCallback<User>() {
                        @Override
                        public void onSuccess(User data, String message) {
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
                },no->{

                });

            }
        });
        return binding.getRoot();
    }

    @Override
    public void onResume() {
        super.onResume();
        ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.updatePassword));
    }
}