package com.moovintwo.netline.core.services.command;


import java.io.IOException;
import java.util.Map;

// Basic Interface for the command classes. Literal is just the command name in allow lowercase. Aliases follow the same rules. They both technically are command IDs.

public interface Command {

    String literal();

    String description();

    String[] aliases();

    Argument<?>[] arguments();

    Map<String, Command> subCommands();

    void execute(CommandContext ctx) throws IOException;

}
