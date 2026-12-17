package com.example.taskmanagement.notification;

import static android.content.ContentValues.TAG;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.taskmanagement.MyApplication;
import com.example.taskmanagement.R;
import com.example.taskmanagement.api.ApiSesson;
import com.example.taskmanagement.databinding.FragmentNotificationBinding;
import com.example.taskmanagement.task.TaskDisplayFragment;
import com.google.gson.Gson;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class NotificationFragment extends Fragment {

    FragmentNotificationBinding binding;
    List<Notification_Entity> notificationEntities = new ArrayList<>();
    NotificationAdapter notificationAdapter;
    NotificationDatabase database;
    int id;

    public NotificationFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentNotificationBinding.inflate(inflater, container, false);
        binding.notificationList.setHasFixedSize(true);
        binding.notificationList.setLayoutManager(new LinearLayoutManager(getContext()));
        notificationAdapter = new NotificationAdapter(getContext(), notificationEntities);
        binding.notificationList.setAdapter(notificationAdapter);
        database = MyApplication.getInstance().getDatabase();

        NotificationRepository notificationRepository = new NotificationRepository(database.notificationDAO());
        NotificationViewModel notificationViewModel = new NotificationViewModel(notificationRepository);
        int userId = ApiSesson.getUserId(requireContext());

        notificationViewModel.getNotificationsByUserId(
                userId,
                list -> {
                    Log.d("Notification List", "ongetList: " + userId);
                    requireActivity().runOnUiThread(() -> {

                        notificationEntities.addAll(list);
                        notificationAdapter.notifyDataSetChanged();
                    });
                }
        );
        notificationAdapter.setOnNotificationClick(new NotificationAdapter.OnNotificationClick() {
            @Override
            public void OnClick(Notification_Entity notificationEntity) {
                notificationViewModel.markAsRead(notificationEntity.getId());
                notificationAdapter.notifyDataSetChanged();
                notificationEntity.setRead(true);
                Log.d(TAG, "OnClick: " + notificationEntity.getDataJson());

                try {

                    Map<String, Object> json = new Gson().fromJson(notificationEntity.getDataJson(), Map.class);


                    JSONObject jsonObject = new JSONObject(notificationEntity.getDataJson());
                    JSONObject jsonObject1 = jsonObject.getJSONObject("data");
                    String id = jsonObject1.getString("task_id");


                    getParentFragmentManager()
                            .beginTransaction()
                            .replace(R.id.fragmentContainer, TaskDisplayFragment.getInstance(id))
                            .addToBackStack(null)
                            .commit();

                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }


            }
        });
        return binding.getRoot();
    }
}