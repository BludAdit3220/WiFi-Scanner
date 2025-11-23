package com.example.wifiscanner.events;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class EventManager {

    private static EventManager instance;

    private HashMap<Events.EventID, ArrayList<EventListener>> eventListeners;


    private EventManager() {
        eventListeners = new HashMap<Events.EventID, ArrayList<EventListener>>();
    }

    public static EventManager sharedInstance() {
        if (instance == null) {
            instance = new EventManager();
        }

        return instance;
    }

    public void addListener(EventListener listener, Events.EventID eventID) {
        ArrayList<EventListener> listenerList = eventListeners.get(eventID);
        if (listenerList == null) {
            listenerList = new ArrayList<EventListener>();
            listenerList.add(listener);
            eventListeners.put(eventID, listenerList);
        }
        else if (listenerList.contains(listener) == false) {
            listenerList.add(listener);
        }
    }

    public void sendEvent(Events.EventID eventID) {
        for (Map.Entry<Events.EventID, ArrayList<EventListener>> entry : eventListeners.entrySet()) {
            if (entry.getKey() ==  eventID) {
                ArrayList<EventListener> listenerList = entry.getValue();
                for (EventListener listener : listenerList) {
//		    		Log.d(Util.LOG_TAG, "EventManager::sendEvent() : " + eventID + " : " + listener.getClass().toString());
                    listener.handleEvent(eventID);
                }
                return;
            }
        }
    }
}