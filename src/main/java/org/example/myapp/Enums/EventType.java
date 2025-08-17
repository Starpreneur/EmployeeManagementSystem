package org.example.myapp.Enums;

public enum EventType {

    EVENT(1,"Event"),
    NOTICE(2,"Notice"),
    MEETING(3,"Meeting");

    public int id;
    public String name;

    EventType(int id,String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
