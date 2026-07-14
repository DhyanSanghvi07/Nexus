/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author Admin
 */
public class ClientRegister {
    private final Map<String, ClientHandler> activeUsers = new ConcurrentHashMap<>();
    
    public void removeMe(String userName) {
    	activeUsers.remove(userName);
    }
    
    public void add(String userName, ClientHandler handler) {
    	activeUsers.put(userName, handler);
    }

    public void sendTo(String userName, String message) {
    	ClientHandler handler = activeUsers.get(userName);
    	if (handler != null) {
            handler.send(message);
        }
    }
}
