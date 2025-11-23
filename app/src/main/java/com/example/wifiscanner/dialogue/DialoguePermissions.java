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

import com.example.wifiscanner.MainActivity;
import com.example.wifiscanner.R;

import java.util.List;


public class DialoguePermissions
        extends Dialog
        implements android.view.View.OnClickListener {

    public Activity activity;

    public TextView permissionHeader;
    public TextView permissionInfo;
    public TextView permissionInfoURL;
    public TextView permissionFooter;
    public Button buttonOk;

    public List<String> permissionsToRequest;


    public DialoguePermissions(Activity activity, List<String> permissionsToRequest) {
        super(activity);
        this.activity               = activity;
        this.permissionsToRequest   = permissionsToRequest;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_permissions);
        getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        permissionHeader    = (TextView) findViewById(R.id.tv_dialog_permission_header);
        permissionInfo      = (TextView) findViewById(R.id.tv_dialog_permission_info);
        permissionInfoURL   = (TextView) findViewById(R.id.tv_dialog_permission_info_url);
        permissionFooter    = (TextView) findViewById(R.id.tv_dialog_permission_footer);

        permissionInfoURL.setMovementMethod(LinkMovementMethod.getInstance());

        if (android.os.Build.VERSION.SDK_INT < 26) {
            permissionHeader.setText("The app requires all requested permissions to work properly.");
            permissionInfo.setVisibility(View.GONE);
        } else {
            // API VERSION >= 26
            String requirements = "";
            if (android.os.Build.VERSION.SDK_INT >= 26) {
                permissionHeader.setText("To get scan results the following requirements must be met:");
                requirements += "• the app has the permission to query the location services";
            }

            if (android.os.Build.VERSION.SDK_INT >= 29) {
                requirements += "\n\n• the location services on the device are enabled (Settings > Location)";
            }

            permissionInfo.setText(requirements);
        }

        permissionFooter.setText("If your system supports it, you can grant the permissions in the next step.");

        buttonOk = (Button) findViewById(R.id.button_dialog_ok);
        buttonOk.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.button_dialog_ok) {
        }

        dismiss();

        MainActivity ma = (MainActivity) activity;
        ma.requestPermissions(permissionsToRequest.toArray(new String[permissionsToRequest.size()]));
    }
}