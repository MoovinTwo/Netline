package com.moovintwo.netline.core.services.command;

public class Argument<T> {

    private final String name;
    private final Class<T> type;

    public Argument(String name, Class<T> type) {
        this.name = name;
        this.type = type;
    }

    public String name() {
        return name;
    }

    public Class<T> type() {
        return type;
    }

}