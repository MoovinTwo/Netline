package com.moovintwo.netline.commands.connect.connect;

import com.moovintwo.netline.core.network.server.Server;
import com.moovintwo.netline.core.services.command.Argument;
import com.moovintwo.netline.core.services.command.Command;
import com.moovintwo.netline.core.services.command.CommandContext;

import java.io.IOException;
import java.util.Map;

public class ServerConnect implements Command {
    @Override
    public String literal() {
        return "server";
    }

    @Override
    public String description() {
        return "";
    }

    @Override
    public String[] aliases() {
        return new String[0];
    }

    @Override
    public Argument<?>[] arguments() {
        return new Argument[]{
                new Argument<>("port", Integer.class),
        };
    }

    @Override
    public Map<String, Command> subCommands() {
        return Map.of();
    }

    @Override
    public void execute(CommandContext ctx) throws IOException {
        Server server = new Server(ctx.getNetline(), ctx.get("port"));
    }
}
