package com.example.wifiscanner.events;

public interface EventListener {

    public abstract void handleEvent(Events.EventID eventID);
}