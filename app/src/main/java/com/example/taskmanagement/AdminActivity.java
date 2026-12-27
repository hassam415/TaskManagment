package com.example.taskmanagement;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;

import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;

import com.example.taskmanagement.calendar.CalendarFragment;
import com.example.taskmanagement.dashboard.DashboardFragment;
import com.example.taskmanagement.databinding.ActivityMainBinding;
import com.example.taskmanagement.department.DepartmentFragment;
import com.example.taskmanagement.kanbanboard.KanbanFragment;
import com.example.taskmanagement.notification.NotificationFragment;
import com.example.taskmanagement.notification.NotificationHelper;
import com.example.taskmanagement.profile.ProfileFragment;
import com.example.taskmanagement.project.ProjectFragment;
import com.example.taskmanagement.report.ReportFragment;
import com.example.taskmanagement.task.TaskDisplayFragment;
import com.example.taskmanagement.task.TaskListFragment;
import com.example.taskmanagement.team.TeamFragment;
import com.example.taskmanagement.user.UserListFragment;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.messaging.FirebaseMessaging;

public class AdminActivity extends MyBaseActivity implements NavigationView.OnNavigationItemSelectedListener {

    ActionBarDrawerToggle toggle;
    ActivityMainBinding binding;
    FirebaseAuth mauth;
    private final ActivityResultLauncher<String> notificationPermissionLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.RequestPermission(),
                    isGranted -> {

                        if (isGranted) {


                        } else {
                            Toast.makeText(
                                    this,
                                    "Notification Permission Denied",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
            );

    @Override
    public String gettoolbartitle() {
        return "Admin Panel";
    }

    @Override
    public View getView() {
        mauth = FirebaseAuth.getInstance();
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        binding.navigation.setNavigationItemSelectedListener(this);
        super.binding.filterBtn.setVisibility(View.GONE);
        toggle = new ActionBarDrawerToggle(this, binding.drawerLayout, super.binding.toolbar, R.string.open, R.string.close);
        binding.drawerLayout.addDrawerListener(toggle);
        toggle.getDrawerArrowDrawable().setColor(ContextCompat.getColor(this, R.color.white));
        toggle.syncState();
        getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer, new DashboardFragment()).commit();
        setToolbarText(getResources().getString(R.string.Dashboard));
        binding.getRoot().post(()->{
            handleNotificationIntent(getIntent());
        });
        requestNotificationPermission();
getFCMToken();
        return binding.getRoot();
    }

    private void handleNotificationIntent(Intent intent) {
        if (intent == null) {
            return;
        }

        boolean openTask = intent.getBooleanExtra(
                "open_task_detail", false
        );

        if (!openTask) {
            return;
        }

        String taskId = intent.getStringExtra("task_id");

        if (taskId == null || taskId.isEmpty()) {
            Log.e("NotificationClick", "Task ID not received");
            return;
        }

        Log.d("NotificationClick", "Received Task ID: " + taskId);

        TaskDisplayFragment fragment = new TaskDisplayFragment();

        Bundle bundle = new Bundle();
        bundle.putString("Id", taskId);
        fragment.setArguments(bundle);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit();

        intent.removeExtra("open_task_detail");
        intent.removeExtra("task_id");
    }

    private void getFCMToken() {
        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(task -> {
            if (task.isSuccessful()){
                String token =task.getResult();
                Log.d("Notification", "getFCMToken: "+token);
            }
        });
    }

    private void requestNotificationPermission() {

        NotificationHelper.creatNotificationChannel(this);

        Log.d("NOTIFICATION_TEST", "Permission method called");

        if (Build.VERSION.SDK_INT >= 33) {

            int permission = ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
            );

            Log.d("NOTIFICATION_TEST", "Permission status: " + permission);

            if (permission != PackageManager.PERMISSION_GRANTED) {

                Log.d("NOTIFICATION_TEST", "Requesting permission");

                notificationPermissionLauncher.launch(
                        Manifest.permission.POST_NOTIFICATIONS
                );

            } else {

                Log.d("NOTIFICATION_TEST", "Permission already granted");


            }

        } else {

            Log.d("NOTIFICATION_TEST", "Android version below 13");

           
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
        int id = menuItem.getItemId();
        if (id == R.id.dashboard) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer, new DashboardFragment()).commit();
            setToolbarText(getResources().getString(R.string.Dashboard));
        }
        if (id==R.id.project){
            getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new ProjectFragment()).addToBackStack(null).commit();
            setToolbarText(getResources().getString(R.string.Projects_Workspace));
        }
        if (id == R.id.user) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer, new UserListFragment()).addToBackStack(null).commit();
            setToolbarText(getResources().getString(R.string.User_Managment));

        }
        if (id == R.id.task) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer, new TaskListFragment()).addToBackStack(null).commit();
            setToolbarText(getResources().getString(R.string.app_name));

        }
        if (id==R.id.profile){
            getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new ProfileFragment()).addToBackStack(null).commit();
            setToolbarText(getString(R.string.profile));
        }


        if (id==R.id.report){
            getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new ReportFragment()).addToBackStack(null).commit();
            setToolbarText(getResources().getString(R.string.Reports));
        }
if (id==R.id.kanbanboard){
    getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new KanbanFragment()).addToBackStack(null).commit();
    setToolbarText(getResources().getString(R.string.kanban_board));
}


if (id==R.id.team){
    getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new TeamFragment()).addToBackStack(null).commit();
    setToolbarText(getResources().getString(R.string.Team_Operational_Squads));
}
if (id==R.id.calendar){
    getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new CalendarFragment()).addToBackStack(null).commit();
    setToolbarText(getResources().getString(R.string.Interactive_Calendar_Deadline));

}
if (id==R.id.department){
    getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new DepartmentFragment()).addToBackStack(null).commit();
    setToolbarText(getResources().getString(R.string.department));
}
if (id==R.id.notificatons){
    getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer,new NotificationFragment()).addToBackStack(null).commit();
    setToolbarText(getResources().getString(R.string.notification));
}
        binding.drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
    @Override
    public void onBackPressed() {

        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {

            binding.drawerLayout.closeDrawer(GravityCompat.START);

        } else {
            super.onBackPressed();
        }
    }
    @Override
    protected void onNewIntent(@NonNull Intent intent) {
        super.onNewIntent(intent);

        setIntent(intent);

        handleNotificationIntent(intent);
    }
}
