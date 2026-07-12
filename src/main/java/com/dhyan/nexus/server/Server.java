/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import java.io.IOException;

/**
 *
 * @author Admin
 */
public class Server {
    private static Map<String, ClientHandler> list = new HashMap<>();
    private static final int PORT = 2209;
    public static void main(String[] args) {
    	try(ServerSocket server = new ServerSocket(PORT)) {
    		System.out.println("Server started");
		    System.out.println("Listening on port " + PORT);
    		while(true) {
	    		Socket client = server.accept();
	    		System.out.println("Client Connected");
	    		ClientHandler handler = new ClientHandler(client);
    		}
    	} catch(IOException e) {
    		e.printStackTrace();
    	}
    }

    public static void removeMe(String userName) {
    	list.remove(userName);
    }
    
    public static void add(String userName, ClientHandler handler) {
    	list.put(userName, handler);
    }

    public static void sendTo(String userName, String message) {
    	ClientHandler handler = list.get(userName);
    	handler.send(message);
    }
}
