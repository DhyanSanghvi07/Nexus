/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server;

import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.packets.Packet;
import com.dhyan.nexus.common.parser.XMLParser;
import com.dhyan.nexus.common.serializer.Serializer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;

/**
 *
 * @author Admin
 */
public class ClientHandler implements Runnable {

    private final Socket socket;
    private final BufferedReader in;
    private final PrintStream out;
    private final ClientRegistry registry;
    private String userName;

    public ClientHandler(Socket socket, ClientRegistry registry) throws IOException {
        this.socket = socket;
        this.registry = registry;
        this.userName = null;
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintStream(socket.getOutputStream());
        new Thread(this).start();
    }

    @Override
    public void run() {
       try {
            String xml;
            while((xml = in.readLine()) != null) {
                Packet packet = XMLParser.parse(xml);
                if (packet.getType() == PacketType.LOGOUT)
                    break;
                ServerPacketHandler.handle(packet, this, registry);
            }
        } catch(IOException e) {
            System.out.println("Client disconnected: " + (userName != null ? userName : "unknown"));
        } finally {
           ServerPacketHandler.handleLogout(this, registry);
           try {
               disconnect();
           } catch(IOException e) {
               e.printStackTrace();
           }
       }
    }

    

    public void send(Packet packet) {
        out.println(Serializer.serialize(packet));
    }
    
    private void disconnect() throws IOException {
        in.close();
        out.close();
        socket.close();
    }
    
    public void setUserName(String userName) {
        this.userName = userName;
    }
    
    public String getUserName() {
        return userName;
    }
    
}
