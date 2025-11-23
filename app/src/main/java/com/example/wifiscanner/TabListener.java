package com.example.wifiscanner;


import android.app.ActionBar;
import android.app.ActionBar.Tab;
import android.app.Fragment;
import android.app.FragmentTransaction;


public class TabListener implements ActionBar.TabListener {

    Fragment fragment;
    MainActivity mainActivity;

    public TabListener(MainActivity mainActivity, Fragment fragment) {
        this.fragment = fragment;
        this.mainActivity = mainActivity;
    }

    public void onTabSelected(Tab tab, FragmentTransaction ft) {
        ft.replace(R.id.activity_main, fragment);
    }

    public void onTabUnselected(Tab tab, FragmentTransaction ft) {
        ft.remove(fragment);
    }

    public void onTabReselected(Tab tab, FragmentTransaction ft) {
        // nothing done here
    }
}