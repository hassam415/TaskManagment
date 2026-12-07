package com.example.taskmanagement.customClasses;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.example.taskmanagement.R;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class CustomMaterialDialogues {
    Context context;
AlertDialog LoadingDialogue;
    public CustomMaterialDialogues(Context context) {
        this.context = context;
    }

    public void confirmationDialogue(String message,View.OnClickListener yesClick,View.OnClickListener noClick){

        LayoutInflater inflater=LayoutInflater.from(context);
        View view=inflater.inflate(R.layout.confirmation_dialogue,null,false);
        MaterialAlertDialogBuilder builder=new MaterialAlertDialogBuilder(context);
        builder.setView(view);
            AlertDialog alertDialog=builder.create();
        Button noBtn=view.findViewById(R.id.noBtn);
        Button yesBtn=view.findViewById(R.id.yesBtn);
        TextView dialogue_message=view.findViewById(R.id.dialogue_message);
        dialogue_message.setText(message);

        yesBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                alertDialog.dismiss();
                yesClick.onClick(v);
            }
        });
        noBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                alertDialog.dismiss();
                noClick.onClick(v);
            }
        });
       alertDialog.show();
     alertDialog.setCancelable(false);

    }
    public void ErrorDialogue(String message){
        LayoutInflater inflater=LayoutInflater.from(context);
        View view=inflater.inflate(R.layout.warning_dialogue,null,false);
        MaterialAlertDialogBuilder builder=new MaterialAlertDialogBuilder(context);
        builder.setView(view);
        AlertDialog  dialog=builder.create();
        dialog.setCancelable(false);
        Button yesBtn=view.findViewById(R.id.yesBtn);
        TextView dialogue_message=view.findViewById(R.id.dialogue_message);
        dialogue_message.setText(message);
        yesBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }
    public void LoadingDailogue(){
        LayoutInflater inflater=LayoutInflater.from(context);
        View view=inflater.inflate(R.layout.loading_dialogue,null,false);
        MaterialAlertDialogBuilder builder=new MaterialAlertDialogBuilder(context);
        builder.setView(view);
         LoadingDialogue= builder.create();
        LoadingDialogue.setCancelable(false);
        LoadingDialogue.show();
    }
    public void DialogueDismiss(){
        if (LoadingDialogue.isShowing()){
            LoadingDialogue.dismiss();
        }
    }
}
