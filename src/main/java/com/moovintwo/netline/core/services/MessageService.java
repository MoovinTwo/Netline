package com.moovintwo.netline.core.services;

import com.moovintwo.netline.core.services.command.CommandService;

import java.io.*;
import java.util.Arrays;

public class MessageService {

    String message;

    public MessageService(CommandService cmdService, BufferedReader in) throws IOException {

        // This active bool is just to run the BufferedReader so it can read from the terminal

        boolean active = true;

        while (active) {
            message = in.readLine();

            String commandLine = message.substring(1);
            String[] parts = commandLine.split(" ");

            String literal = parts[0];
            String[] args = Arrays.copyOfRange(parts, 1, parts.length);

            cmdService.runCommand(literal, args);

        }

    }

    public String getMessage() { return message; }

}
