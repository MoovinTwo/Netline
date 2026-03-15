package com.moovintwo.netline.core.services.command;

import com.moovintwo.netline.Netline;

import java.util.HashMap;
import java.util.Map;

public class CommandContext {

    // Cmd context is what allows the commands to get certain data

    private final Netline netline;

    private final Map<String, Object> values = new HashMap<>();

    public CommandContext(Netline netline) {
        this.netline = netline;
    }

    public Netline getNetline() {
        return netline;
    }

    public void set(String name, Object value) {
        values.put(name, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(String name) {
        return (T) values.get(name);
    }

}