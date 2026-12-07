package com.example.taskmanagement.user;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.R;
import com.example.taskmanagement.databinding.FragmentUserDetail2Binding;

public class UserDetailFragment extends Fragment {
FragmentUserDetail2Binding binding;
int id;
    public UserDetailFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding=FragmentUserDetail2Binding.inflate(inflater,container,false);
        Bundle bundle=getArguments();
        if (bundle!=null){
            id=bundle.getInt("id");
            String name=bundle.getString("name");
            String email=bundle.getString("email");
            String job=bundle.getString("job");
            String role=bundle.getString("role");
            binding.userName.setText(name);
            binding.userEmail.setText(email);
            binding.userJob.setText(job);
            binding.userRole.setText(role);

        }
        binding.paswordcard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UserUpdatePasswordFragment fragment=new UserUpdatePasswordFragment();
                Bundle bundle1=new Bundle();
                bundle1.putInt("id",id);
                fragment.setArguments(bundle1);
                Log.e("Api", "onClick: "+id);
                getParentFragmentManager().beginTransaction().hide(UserDetailFragment.this).add(R.id.fragmentContainer,fragment).addToBackStack(null).commit();
            }
        });
        return binding.getRoot();

    }

    @Override
    public void onResume() {
        super.onResume();
        ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.userDetail));
    }
}
