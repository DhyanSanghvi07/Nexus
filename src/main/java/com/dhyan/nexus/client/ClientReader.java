/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client;

import com.dhyan.nexus.common.packets.Packet;
import com.dhyan.nexus.common.parser.XMLParser;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 *
 * @author Admin
 */
public class ClientReader implements Runnable {
    private final BufferedReader in;
    private final Client client;
    
    ClientReader(Socket socket, Client client) throws IOException {
        this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        this.client = client;
    }

    public void run() {
    	try{
            String xml;
            while((xml = in.readLine()) != null) {
                Packet packet = XMLParser.parse(xml);
                System.out.println(packet);
                ClientPacketHandler.handle(packet, client);
            }
    	} catch(IOException e) {
            System.out.println("Client Disconnected!!");
    	}
    }
}
