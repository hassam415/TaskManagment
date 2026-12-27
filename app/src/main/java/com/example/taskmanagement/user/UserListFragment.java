
package com.example.taskmanagement.user;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.databinding.Observable;
import androidx.databinding.ObservableList;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.MyBaseFragment;
import com.example.taskmanagement.R;
import com.example.taskmanagement.USerViewModel;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.factory.ViewModelFactory;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class UserListFragment extends MyBaseFragment {

    RecyclerView userrecyler;
    FloatingActionButton userbtn;

    USerViewModel uSerViewModel;
    UserAdapter userAdapter;

    List<User> userList;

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
ViewModelFactory  viewModelFactory=new ViewModelFactory();
authViewModel=new ViewModelProvider(this,viewModelFactory).get(AuthViewModel.class);
userList=authViewModel.users;
        userrecyler = view.findViewById(R.id.userrecyeler);
        userbtn = view.findViewById(R.id.userbtn);

        userrecyler.setHasFixedSize(true);

        userrecyler.setLayoutManager(new LinearLayoutManager(requireContext()));

        userAdapter = new UserAdapter(requireContext(), userList,this);
        userrecyler.setAdapter(userAdapter);
        materialDialogues = new CustomMaterialDialogues(requireContext());
        ImageView filterBtn = requireActivity().findViewById(R.id.filterBtn);
        filterBtn.setVisibility(View.GONE);
        authViewModel.users.addOnListChangedCallback(new ObservableList.OnListChangedCallback() {
            @Override
            public void onChanged(ObservableList sender) {
                userAdapter.notifyDataSetChanged();
            }

            @Override
            public void onItemRangeChanged(ObservableList sender, int positionStart, int itemCount) {
                userAdapter.notifyDataSetChanged();
            }

            @Override
            public void onItemRangeInserted(ObservableList sender, int positionStart, int itemCount) {
                userAdapter.notifyDataSetChanged();
            }

            @Override
            public void onItemRangeMoved(ObservableList sender, int fromPosition, int toPosition, int itemCount) {
                userAdapter.notifyDataSetChanged();
            }

            @Override
            public void onItemRangeRemoved(ObservableList sender, int positionStart, int itemCount) {
                userAdapter.notifyDataSetChanged();
            }
        });
authViewModel.isLoading.addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() {
    @Override
    public void onPropertyChanged(Observable sender, int propertyId) {
        if (Boolean.TRUE.equals(authViewModel.isLoading.get())){
            showProgressBar();
        }else {
            hideProgressBar();
        }
    }
});
if (userList.isEmpty()){
    authViewModel.getCurrentUser(new ApiResponseCallback<List<User>>() {
        @Override
        public void onSuccess(List<User> data, String message) {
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
        getParentFragmentManager().beginTransaction().replace(R.id.fragmentContainer,fragment).addToBackStack(null).commit();
    }
});
        userbtn.setOnClickListener(v -> {

            getParentFragmentManager()
                    .beginTransaction().replace(R.id.fragmentContainer,new UserFragment())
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


    }

    @Override
    public void onResume() {
        super.onResume();
        ((AdminActivity) requireActivity()).setToolbarText(
                getResources().getString(R.string.User_Managment)
        );
    }


}
