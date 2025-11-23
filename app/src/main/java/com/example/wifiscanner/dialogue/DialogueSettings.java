package com.example.wifiscanner.dialogue;


import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.wifiscanner.R;
import com.example.wifiscanner.Util;


public class DialogueSettings
        extends Dialog
        implements View.OnClickListener {

    public Activity activity;
    public Button buttonOk;

    EditText etScanDelay;


    public DialogueSettings(Activity activity) {
        super(activity);
        this.activity = activity;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_settings);
        getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        buttonOk = (Button) findViewById(R.id.button_dialog_settings_ok);
        buttonOk.setOnClickListener(this);

        SharedPreferences sharedPrefs = activity.getPreferences(Context.MODE_PRIVATE);
        float scanDelay = sharedPrefs.getFloat(Util.PREF_SETTING_SCAN_DELAY, Util.getDefaultScanDelay());

        etScanDelay = (EditText) findViewById(R.id.et_dialog_settings_scan_delay);
        etScanDelay.setText(String.valueOf(scanDelay / 1000));

        if (android.os.Build.VERSION.SDK_INT >= 28) {
            TextView tvScanDelayInfo = (TextView) findViewById(R.id.tv_dialog_settings_scan_delay_info);
            tvScanDelayInfo.setText("Since Android 9, each foreground app can only scan four times in a 2-minute period. Therefore, the scan delay should be set to at least " + Util.getDefaultScanDelay() / 1000f + " seconds to get continuous scan results.");
        }
    }

    public void onClickOk() {
        float scanDelay = 0;
        try {
            scanDelay = Float.parseFloat(etScanDelay.getText().toString()) * 1000;
        } catch (Exception e) {
            return;
        }

        // save scan delay
        SharedPreferences.Editor editor = activity.getPreferences(Context.MODE_PRIVATE).edit();
        editor.putFloat(Util.PREF_SETTING_SCAN_DELAY, scanDelay);

        editor.commit();

        dismiss();
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.button_dialog_settings_ok) {
            onClickOk();
        } else {
            dismiss();
        }
    }
}