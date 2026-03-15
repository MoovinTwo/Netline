package com.moovintwo.netline.core.services.command;

import com.moovintwo.netline.Netline;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CommandService {

    String prefix;
    Netline netline;

    public CommandService(Netline netline, String prefix) { this.prefix = prefix; this.netline = netline; }

    private final Map<String, Command> commands = new HashMap<>();

    // The system for commands is pretty simple, but the command service handles the processing of the commands. We have a HashMap that contains all the commands and each one of its aliases.

    public void register(Command command) {

        commands.put(command.literal(), command);

        for (String alias : command.aliases()) {
            commands.put(alias, command);
        }

    }

    public void runCommand(String literal, String[] args) throws IOException {

        Command command = commands.get(literal);

        if (command == null) {
            System.out.println("Unknown command");
            return;
        }

        int argIndex = 0;

        // Detect subcommand
        if (args.length > 0 && command.subCommands().containsKey(args[0])) {
            command = command.subCommands().get(args[0]);
            argIndex = 1;
        }

        Argument<?>[] expected = command.arguments();

        if (args.length - argIndex < expected.length) {
            System.out.println("Usage: /" + literal);
            return;
        }

        CommandContext ctx = new CommandContext(netline);

        for (int i = 0; i < expected.length; i++) {

            Argument<?> arg = expected[i];
            String value = args[argIndex + i];

            Object parsed = parse(value, arg.type());

            ctx.set(arg.name(), parsed);
        }

        command.execute(ctx);
    }

    private Object parse(String value, Class<?> type) {

        if (type == Integer.class)
            return Integer.parseInt(value);

        if (type == Double.class)
            return Double.parseDouble(value);

        if (type == Boolean.class)
            return Boolean.parseBoolean(value);

        return value;
    }


}
