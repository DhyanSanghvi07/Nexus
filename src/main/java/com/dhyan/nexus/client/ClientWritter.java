/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;

/**
 *
 * @author Admin
 */
public class ClientWritter implements Runnable {
    private final Socket client;
    ClientWritter(Socket client) {
    	this.client = client;
    }

    public void run() {
    	try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
    		PrintStream out = new PrintStream(client.getOutputStream());
    		String input = "";
	    	String message = "";
	    	String userName = "";
	    	while(true) {
	    		System.out.print("What to do(exit/message): ");
	    		input = br.readLine();
	    		if(input.equalsIgnoreCase("exit")) break;
	    		System.out.print("To: ");
	    		userName = br.readLine();
	    		System.out.print("Message: ");
	    		message = br.readLine();
				out.println(getFormattedMessageTo(userName, message));
    		}
    	} catch(IOException e) {
    		System.out.println("You typed exitted!, Exiting...");
    	}
    }

    public String getFormattedMessageTo(String userName, String message) {
    	System.out.println("In ClientWritter:  " + "type: messageTo; to: " + userName + "; body: " + message);
    	return "type: messageTo; to: " + userName + "; body: " + message;
    }
}

