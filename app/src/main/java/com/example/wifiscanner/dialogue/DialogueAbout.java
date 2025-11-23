package com.example.wifiscanner.dialogue;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import com.example.wifiscanner.BuildConfig;
import com.example.wifiscanner.R;


public class DialogueAbout
        extends Dialog
        implements android.view.View.OnClickListener {

    public Activity activity;
    public Button buttonClose;


    public DialogueAbout(Activity activity) {
        super(activity);
        this.activity = activity;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_about);
        getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        buttonClose = (Button) findViewById(R.id.button_dialog_close);
        buttonClose.setOnClickListener(this);

        TextView tvVersion = (TextView) findViewById(R.id.tv_dialog_about_version);
        tvVersion.setText("Version: " + BuildConfig.VERSION_NAME);

        TextView tvAppID = (TextView) findViewById(R.id.tv_dialog_about_app_id);
        tvAppID.setText("App-ID: " + BuildConfig.APPLICATION_ID);

        TextView tvWebsiteURL = (TextView) findViewById(R.id.tv_dialog_about_website_url);
        tvWebsiteURL.setMovementMethod(LinkMovementMethod.getInstance());

        TextView tvPermissionURL = (TextView) findViewById(R.id.tv_dialog_about_permission_info_url);
        tvPermissionURL.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.button_dialog_close) {
            dismiss();
        }
    }
}
