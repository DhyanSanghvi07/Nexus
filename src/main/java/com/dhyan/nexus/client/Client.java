/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client;

import com.dhyan.nexus.common.packets.Packet;
import com.dhyan.nexus.common.packets.auth.LoginPacket;
import com.dhyan.nexus.common.serializer.Serializer;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class Client {
    private static final String HOST = "localhost";
    private static final int PORT_NO = 2209;

    public static void main(String[] args) {
    	try(Socket client = new Socket(HOST, PORT_NO); PrintStream out = new PrintStream(client.getOutputStream()); BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {	
            // Get UserName
            System.out.print("Enter your work: ");
            String work = br.readLine();
            String packet = "";
            String email, password, username, body;

            switch(work) {
                case "login" :
                    System.out.print("Enter email: ");
                    email = br.readLine();
                    System.out.print("Enter password: ");
                    password = br.readLine();
                    packet = ClientWorkHandler.handleLogin(email, password);
                    break;
                case "register" :
                    System.out.println("Enter Username: ");
                    username = br.readLine();
                    System.out.print("Enter email: ");
                    email = br.readLine();
                    System.out.print("Enter password: ");
                    password = br.readLine();
                    packet = ClientWorkHandler.handleRegister(username, email, password);
                    break;
                case "logout" :
                    packet = ClientWorkHandler.handleLogout();
                    break;
                case "message" :
                    System.out.println("Enter reciever username: ");
                    username = br.readLine();
                    System.out.print("Enter message: ");
                    body = br.readLine();
                    packet = ClientWorkHandler.handleMessage(username, body);
                    break;
                    
            }
            
            out.println(packet);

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
