/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 *
 * @author Admin
 */
public class ClientReader implements Runnable {
    private final Socket client;
    ClientReader(Socket client) {
    	this.client = client;
    }

    public void run() {
    	try{
            BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            while(true) {
                String receivedFromServer = in.readLine();
                if(receivedFromServer != null)
                    if(receivedFromServer.equalsIgnoreCase("youExit")) 
                            break;
                    System.out.println(receivedFromServer);
            }
    	} catch(IOException e) {
            System.out.println("Server told to close!");
    	}
    }
}
