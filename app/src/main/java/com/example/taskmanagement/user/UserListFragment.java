
package com.example.taskmanagement.user;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.customClasses.CustomMaterialDialogues;
import com.example.taskmanagement.MyBaseFragment;
import com.example.taskmanagement.R;
import com.example.taskmanagement.USerViewModel;
import com.example.taskmanagement.callback.ResponseCallback;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class UserListFragment extends MyBaseFragment {

    RecyclerView userrecyler;
    FloatingActionButton userbtn;

    USerViewModel uSerViewModel;
    UserAdapter userAdapter;

    List<User> userList = new ArrayList<>();

    AuthViewModel authViewModel;
    CustomMaterialDialogues materialDialogues;


    public UserListFragment() {
        // Required empty public constructor
    }

    @Override
    public int getFragmentLayout() {
        return R.layout.fragment_user_list;
    }

    @Override
    public void initializeChildView(View view) {

        userrecyler = view.findViewById(R.id.userrecyeler);
        userbtn = view.findViewById(R.id.userbtn);

        userrecyler.setHasFixedSize(true);

        userrecyler.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        userAdapter = new UserAdapter(requireContext(), userList,this);
        userrecyler.setAdapter(userAdapter);

        materialDialogues = new CustomMaterialDialogues(requireContext());

        authViewModel = new AuthViewModel(new AuthRepository());

        ImageView filterBtn = requireActivity().findViewById(R.id.filterBtn);
        filterBtn.setVisibility(View.GONE);

userAdapter.setOnUserClick(new UserAdapter.OnUserClick() {
    @Override
    public void OnClick(User user, int position) {
        UserDetailFragment fragment=new UserDetailFragment() ;
        Bundle bundle=new Bundle();
        bundle.putString("name",user.getName());
        bundle.putString("email",user.getEmail());
        bundle.putString("job",user.getJob_title());
        bundle.putString("role",user.getRole());
        bundle.putInt("id",user.getId());
        fragment.setArguments(bundle);
        getParentFragmentManager().beginTransaction().hide(UserListFragment.this).add(R.id.fragmentContainer,fragment).addToBackStack(null).commit();
    }
});
        userbtn.setOnClickListener(v -> {

            getParentFragmentManager()
                    .beginTransaction().hide(this)
                    .add(R.id.fragmentContainer, new UserFragment())
                    .addToBackStack(null)
                    .commit();

        });

        // Delete User
        userAdapter.setOnDelectClick(new UserAdapter.OnDelectClick() {

            @Override
            public void OnClick(int Userid, int position) {

                materialDialogues.confirmationDialogue("Are you sure you want to delete this item?",yes -> {

                    materialDialogues.LoadingDailogue();

                    authViewModel.deleteUser(Userid, new ResponseCallback() {

                        @Override
                        public void onSuccess(Object data, String message) {

                            materialDialogues.DialogueDismiss();

                            userList.remove(position);
                            userAdapter.notifyItemRemoved(position);

                            Toast.makeText(
                                    requireContext(),
                                    ""+message,
                                    Toast.LENGTH_SHORT
                            ).show();
                        }

                        @Override
                        public void onError(String message) {

                            materialDialogues.DialogueDismiss();
                            materialDialogues.ErrorDialogue(message);
                        }
                    });

                }, no -> {
                    // Cancel deletion
                });
            }
        });


        showProgressBar();

        authViewModel.getCurrentUser(new ResponseCallback<List<User>>() {

            @Override
            public void onSuccess(List<User> data, String message) {

                hideProgressBar();

                userList.clear();

                if (data != null) {
                    userList.addAll(data);
                }
                showListMessage(userList);

                userAdapter.notifyDataSetChanged();
            }

            @Override
            public void onError(String message) {

                hideProgressBar();
                ShowListErorMessage(message);
            }
        });
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden){
            ((AdminActivity) requireActivity()).setToolbarText(
                    getResources().getString(R.string.User_Managment)
            );
        }
    }


}
