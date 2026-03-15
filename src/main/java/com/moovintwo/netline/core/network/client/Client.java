package com.moovintwo.netline.core.network.client;

import com.moovintwo.netline.Netline;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Client {

    Socket clientSocket;

    public Client(Netline netline, int port) throws IOException {

        Logger logger = netline.getLogger();


        try {
            this.clientSocket = new Socket("localhost", port);

            logger.log(Level.INFO, "Connected to the server");

        } catch (UnknownHostException e) {
            logger.log(Level.SEVERE, "Unknown host", e);
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Socket error", e);
        }

    }

}
