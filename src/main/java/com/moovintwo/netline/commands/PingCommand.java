package com.moovintwo.netline.network.services.command.commands;

import com.moovintwo.netline.network.services.command.Command;

public class PingCommand implements Command {

    @Override
    public String literal() {
        return "ping";
    }

    @Override
    public String description() {
        return "Replies with pong";
    }

    @Override
    public String[] aliases() {
        return new String[]{"p"};
    }

    @Override
    public void execute(String[] args) {
        System.out.println("Pong!");
    }
}