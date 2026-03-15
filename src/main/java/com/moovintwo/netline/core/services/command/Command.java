package com.moovintwo.netline.network.services.command;

public interface Command {

    String literal();

    String description();

    String[] aliases();

    void execute(String[] args);

}
