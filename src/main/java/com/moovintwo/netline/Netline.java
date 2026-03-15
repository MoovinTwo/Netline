package com.moovintwo.netline;


import com.moovintwo.netline.commands.connect.connect.ConnectCommand;
import com.moovintwo.netline.commands.PingCommand;
import com.moovintwo.netline.core.services.command.CommandService;
import com.moovintwo.netline.core.services.MessageService;

import java.io.*;
import java.util.logging.Logger;

public class Netline {

    Logger logger = Logger.getLogger("Netline");
    BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
    DataOutputStream out = new DataOutputStream(System.out);
    CommandService cmdService = new CommandService(this,"/");

    public Netline() throws IOException {

        cmdService.register(new PingCommand());

        // The connect command breaks when you run the server subcommand
        cmdService.register(new ConnectCommand());

        MessageService msgService = new MessageService(cmdService, in);

    }

    public Logger getLogger() {
        return logger;
    }


}
