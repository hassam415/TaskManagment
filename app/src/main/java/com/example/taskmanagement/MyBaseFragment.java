package com.example.taskmanagement;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.taskmanagement.databinding.FragmentMyBaseBinding;

import java.util.List;


public abstract class MyBaseFragment extends Fragment {

    FragmentMyBaseBinding binding;

    public abstract int getFragmentLayout();

    public abstract void initializeChildView(View view);

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentMyBaseBinding.inflate(inflater, container, false);

        View childView = inflater.inflate(
                getFragmentLayout(),
                binding.fragmentContainer,
                false
        );

        binding.fragmentContainer.addView(childView);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initializeChildView(binding.fragmentContainer.getChildAt(0));
    }

    public void showProgressBar() {
        binding.Loader.setVisibility(View.VISIBLE);
    }

    public void hideProgressBar() {
        binding.Loader.setVisibility(View.GONE);
    }

    public void showListMessage(List list) {
        if (list == null || list.isEmpty()) {
            binding.dataMessage.setVisibility(View.VISIBLE);
        } else {
            binding.dataMessage.setVisibility(View.GONE);
        }
    }
    public void ShowListErorMessage(String message){

        binding.errorMessage.setText(message);
        binding.errorlayout.setVisibility(View.VISIBLE);
    }
    public void hideListErrorMessage(){
        binding.errorlayout.setVisibility(View.GONE);
    }
}
