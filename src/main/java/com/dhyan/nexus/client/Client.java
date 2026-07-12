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
public class Client {
    private static final String HOST = "localhost";
    private static final int PORT_NO = 2209;
    private static String email = "unknown@gmail.com";

    public static void main(String[] args) {
    	try(Socket client = new Socket(HOST, PORT_NO); PrintStream out = new PrintStream(client.getOutputStream()); BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
    		
    		// Get UserName
    		System.out.print("Enter your email: ");
	    	email = br.readLine();
	    	System.out.println("Entered email: " + email);

    		// Send Username for the server to store
    		out.println(email);

    		// Create threads
    		ClientReader reader = new ClientReader(client);
    		Thread tReader = new Thread(reader);
    		tReader.start();
    		ClientWritter writter = new ClientWritter(client);
    		Thread tWritter = new Thread(writter);
    		tWritter.start();
    		tWritter.join();
    	} catch(IOException | InterruptedException e) {
    		e.printStackTrace();
    	}
    }
}
