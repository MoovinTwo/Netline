package com.moovintwo.netline.network.services;

import com.moovintwo.netline.network.services.command.Command;
import com.moovintwo.netline.network.services.command.commandService;

import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class messageService {

    String message;

    public messageService(Logger logger, commandService cmdService, BufferedReader in) throws IOException {

        boolean active = true;

        while (active) {
            message = in.readLine();



        }

    }

    public String getMessage() { return message; }

}
