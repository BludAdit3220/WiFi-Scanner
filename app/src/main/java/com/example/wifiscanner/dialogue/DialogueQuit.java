package com.example.wifiscanner.dialogue;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;

import com.example.wifiscanner.R;
import com.example.wifiscanner.events.EventManager;
import com.example.wifiscanner.events.Events.EventID;


public class DialogueQuit
        extends Dialog
        implements android.view.View.OnClickListener {

    public Activity activity;
    public Button buttonYes;
    public Button buttonNo;


    public DialogueQuit(Activity activity) {
        super(activity);
        this.activity = activity;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_quit);
        getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        buttonYes = (Button) findViewById(R.id.button_dialog_yes);
        buttonYes.setOnClickListener(this);

        buttonNo = (Button) findViewById(R.id.button_dialog_no);
        buttonNo.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.button_dialog_yes) {
            EventManager.sharedInstance().sendEvent(EventID.USER_QUIT);
        } else if (id == R.id.button_dialog_no) {
            dismiss();
        }

        dismiss();
    }
}