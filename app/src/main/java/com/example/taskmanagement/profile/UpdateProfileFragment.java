package com.example.taskmanagement.profile;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.R;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customClasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentUpdateProfileBinding;
import com.example.taskmanagement.user.AuthRepository;
import com.example.taskmanagement.user.AuthViewModel;
import com.example.taskmanagement.user.User;


public class UpdateProfileFragment extends Fragment {
FragmentUpdateProfileBinding binding;
String name,job;
AuthViewModel authViewModel;
CustomMaterialDialogues materialDialogues;
    String dialogueMessage;
    public UpdateProfileFragment() {
        // Required empty public constructor
    }





    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding=FragmentUpdateProfileBinding.inflate(inflater,container,false);
        authViewModel=new AuthViewModel(new AuthRepository());
        materialDialogues=new CustomMaterialDialogues(getContext());

        Bundle bundle=getArguments();
        if (bundle!=null){
            name=bundle.getString("name");
            job=bundle.getString("jobTitle");
        }
        binding.updatename.setText(name);
        binding.updatejobtitle.setText(job);
        binding.updateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nameupdate=binding.updatename.getEditableText().toString();
                String jobUpdate=binding.updatejobtitle.getEditableText().toString();
                UpdateProfileRequest updateProfileRequest=new UpdateProfileRequest();
                updateProfileRequest.setName(nameupdate);
                updateProfileRequest.setJob_title(jobUpdate);

                materialDialogues.confirmationDialogue("Are you Sure you want to Update this profile",yes->{
                    materialDialogues.LoadingDailogue();
                    authViewModel.updateCurrentMe(updateProfileRequest, new ResponseCallback<User>() {
                        @Override
                        public void onSuccess(User data, String message) {

                            materialDialogues.DialogueDismiss();
                            requireActivity().getSupportFragmentManager().popBackStack();
                            Toast.makeText(getContext(), "" + message, Toast.LENGTH_SHORT).show();

                        }

                        @Override
                        public void onError(String message) {
                            materialDialogues.ErrorDialogue(message);
                            materialDialogues.DialogueDismiss();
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
        ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.Account_Setting));
    }

}