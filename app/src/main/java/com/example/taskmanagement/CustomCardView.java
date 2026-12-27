package com.example.taskmanagement;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;

public class CustomCardView extends CardView {


    public CustomCardView(@NonNull Context context) {
        super(context);
        applyStyles();

    }

    public CustomCardView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        applyStyles();

    }

    public CustomCardView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        applyStyles();
    }

    private void applyStyles() {
        float radius = 10 * getResources().getDisplayMetrics().density;
        setCardElevation(3);
        setRadius(radius);
    }
}
