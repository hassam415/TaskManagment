package com.example.taskmanagement;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;

import com.example.taskmanagement.databinding.ActivityMyBaseBinding;

public abstract class MyBaseActivity extends AppCompatActivity {
    ActivityMyBaseBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_my_base);
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    Insets keyboard = insets.getInsets(
                            WindowInsetsCompat.Type.ime()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            Math.max(systemBars.bottom, keyboard.bottom)
                    );

                    return insets;
                });
        binding.toolbar.setTitle(gettoolbartitle());
        binding.container.addView(getView());
        onViewCreated();
    }

    protected void onViewCreated() {

    }

    public void setToolbarText(String toolbarText) {

        binding.toolbar.setTitle(toolbarText);

    }

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LanguageHelper.applyLanguage(newBase));
    }
    public abstract String gettoolbartitle();

    public abstract View getView();
    public void showProgressBar(){
        binding.loadingBar.setVisibility(View.VISIBLE);
    }
    public void HideLoader(){
        binding.loadingBar.setVisibility(View.GONE);
    }
}