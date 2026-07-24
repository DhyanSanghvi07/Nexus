/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client;

import com.dhyan.nexus.common.packets.Packet;
import java.io.IOException;
import java.net.Socket;

/**
 *
 * @author Admin
 */
public class Client {
    private static final String HOST = "localhost";
    private static final int PORT_NO = 2209;
    private Socket socket;
    private ClientReader reader;
    private ClientWriter writer;
    private Thread tReader;
            
    public void connect() {
        try {
            socket = new Socket(HOST, PORT_NO);
            reader = new ClientReader(socket);
            tReader = new Thread(reader);
            tReader.start();
            writer = new ClientWriter(socket);
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    public void disconnect() {
        try{
            if(socket != null && !socket.isClosed()) {
                writer.close();
                socket.close();
            }
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    public void sendPacket(Packet packet) {
        writer.send(packet);
    }

    public boolean isConnected() { return socket!=null && !this.socket.isClosed();}
}
