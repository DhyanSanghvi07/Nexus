/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client;

import com.dhyan.nexus.common.packets.Packet;
import com.dhyan.nexus.common.serializer.Serializer;
import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;

/**
 *
 * @author Admin
 */
public class ClientWriter {
    private final Socket socket;
    private final PrintStream out;
    
    public ClientWriter(Socket socket) throws IOException {
    	this.socket = socket;
        out =  new PrintStream(socket.getOutputStream());
    }
    
    public void send(Packet packet) {
        String packetXML = Serializer.serialize(packet);
        out.println(packetXML);
    }
    
    public void close() {
        out.close();
    }
}

