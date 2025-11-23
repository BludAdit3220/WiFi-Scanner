package com.example.wifiscanner;


import android.app.Activity;
import android.app.Fragment;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.wifiscanner.events.EventManager;
import com.example.wifiscanner.events.Events.EventID;
import com.example.wifiscanner.events.EventListener;


public class FragmentDiagram5GHz
        extends Fragment
        implements EventListener {

    LevelDiagram5GHz levelDiagram;

    private MainActivity mainActivity;


    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        mainActivity = (MainActivity) activity;
        EventManager.sharedInstance().addListener(this, EventID.SCAN_RESULT_CHANGED);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_wlan_diagram_5ghz, container, false);

        levelDiagram = (LevelDiagram5GHz) view.findViewById(R.id.levelDiagram5GHz);
        levelDiagram.updateDiagram(mainActivity);

        mainActivity.invalidateOptionsMenu();
        mainActivity.setCurrentFragmentID(mainActivity.FRAGMENT_ID_DIAGRAM_5GHZ);

        return view;
    }

    @Override
    public void handleEvent(EventID eventID) {
        switch (eventID) {
            case SCAN_RESULT_CHANGED:
                if (levelDiagram == null) {
                    return;
                }

                levelDiagram.updateDiagram(mainActivity);
                break;
            default:
                break;
        }

    }
}