package com.moovintwo.netline.core.network.server;

import com.moovintwo.netline.Netline;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

// https://www.geeksforgeeks.org/java/socket-programming-in-java/ I need to look over how this works before I can rewrite this one

public class Server {

    Socket socket = null;
    ServerSocket serverSocket = null;
    DataInputStream in = null;

    public Server(Netline netline, int port) {

        try
        {
            serverSocket = new ServerSocket(port);
            System.out.println("Server started");

            System.out.println("Waiting for a client ...");

            socket = serverSocket.accept();
            System.out.println("Client accepted");

            in = new DataInputStream(
                    new BufferedInputStream(socket.getInputStream()));

            String m = "";

            while (!m.equals("Over"))
            {
                try
                {
                    m = in.readUTF();
                    System.out.println(m);

                }
                catch(IOException i)
                {
                    System.out.println(i);
                }
            }
            System.out.println("Closing connection");


            socket.close();
            in.close();
        }
        catch(IOException i)
        {
            System.out.println(i);
        }


    }

}
