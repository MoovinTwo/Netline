package com.moovintwo.netline.commands;

import com.moovintwo.netline.core.services.command.Argument;
import com.moovintwo.netline.core.services.command.Command;
import com.moovintwo.netline.core.services.command.CommandContext;

import java.io.IOException;
import java.util.Map;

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
    public Argument<?>[] arguments() {
        return new Argument[0];
    }

    @Override
    public Map<String, Command> subCommands() {
        return Map.of();
    }

    @Override
    public void execute(CommandContext ctx) throws IOException {
        System.out.println("Pong!");
    }

}