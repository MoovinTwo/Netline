package com.moovintwo.netline.network.services.command;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class commandService {

    String prefix;
    public commandService(String prefix) { this.prefix = prefix; }

    private final Map<String, Command> commands = new HashMap<>();

    public void register(Command command) {

        commands.put(command.literal(), command);

        for (String alias : command.aliases()) {
            commands.put(alias, command);
        }

    }

    public void runCommand(String literal, String[] args) {

        Command command = commands.get(literal);

        if (command != null) {
            command.execute(args);
        } else {
            System.out.println("Unknown command: " + literal);
        }

    }


}
