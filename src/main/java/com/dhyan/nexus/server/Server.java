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
    private static final int PORT = 2209;
    private static final ClientRegister register = new ClientRegister();
    public static void main(String[] args) {
    	try(ServerSocket server = new ServerSocket(PORT)) {
    		System.out.println("Server started");
		    System.out.println("Listening on port " + PORT);
    		while(true) {
	    		Socket client = server.accept();
	    		System.out.println("Client Connected");
	    		ClientHandler handler = new ClientHandler(client, register);
    		}
    	} catch(IOException e) {
            e.printStackTrace();
    	}
    }
}
