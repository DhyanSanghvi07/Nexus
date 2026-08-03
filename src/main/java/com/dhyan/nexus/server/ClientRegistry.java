/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server;

import com.dhyan.nexus.common.packets.Packet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author Admin
 */
public class ClientRegistry {
    private final Map<String, ClientHandler> activeUsers = new ConcurrentHashMap<>();
    
    public void remove(String userName) {
    	activeUsers.remove(userName);
    }
    
    public void add(String userName, ClientHandler handler) {
        activeUsers.put(userName, handler);
    }

    public void sendTo(String userName, Packet packet) {
    	ClientHandler handler = activeUsers.get(userName);
    	if (handler != null) {
            handler.send(packet);
        }
    }
    
    public ClientHandler get(String userName) {
        return activeUsers.get(userName);
    }
    
    public boolean isOnline(String userName) {
        return activeUsers.containsKey(userName);
    }
}
