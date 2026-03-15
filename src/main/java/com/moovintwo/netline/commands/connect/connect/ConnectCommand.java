package com.moovintwo.netline.commands.connect;

import com.moovintwo.netline.commands.connect.client.ClientConnect;
import com.moovintwo.netline.core.services.command.Argument;
import com.moovintwo.netline.core.services.command.Command;
import com.moovintwo.netline.core.services.command.CommandContext;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ConnectCommand implements Command {

    private final Map<String, Command> subs = new HashMap<>();

    public ConnectCommand() {
        register(new ClientConnect());
    }

    private void register(Command command) {
        subs.put(command.literal(), command);
    }

    @Override
    public String literal() {
        return "connect";
    }

    @Override
    public String description() {
        return "Starts up a client socket";
    }

    @Override
    public String[] aliases() {
        return new String[]{"startup"};
    }

    @Override
    public Argument<?>[] arguments() {
        return new Argument[0];
    }

    @Override
    public Map<String, Command> subCommands() {
        return subs;
    }


    @Override
    public void execute(CommandContext ctx) throws IOException {
        ctx.getNetline().getLogger().info("Usage: /connect <client/server>");
    }
}
