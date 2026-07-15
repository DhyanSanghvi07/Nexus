/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server;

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

    private Socket client;
    private BufferedReader in;
    private PrintStream out;
    private Thread t;
    private String userName;
    private ClientRegister register;

    public ClientHandler(Socket client, ClientRegister register) throws IOException {
        this.client = client;
        this.register = register;
        in = new BufferedReader(new InputStreamReader(client.getInputStream()));
        out = new PrintStream(client.getOutputStream());
        t = new Thread(this);
        t.start();
    }

    @Override
    public void run() {
        try {
            // Get User Name
            userName = in.readLine();
            System.out.println("In ClientHandler name: " + userName);
            register.add(userName, this);

            String input = "";
            while (!((input = in.readLine()) == null ? "temp" : input).equalsIgnoreCase("exit")) {
                if (input == null) {
                    System.out.println("A client disconnected!");
                    return;
                }
                System.out.println("Got: " + input);
                processMessage(input);
            }
            // Make the client exit as well
            out.println("youExit");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (userName != null) {
                register.removeMe(userName);
            }
            try {
                this.client.close();
                this.in.close();
                this.out.close();
            } catch(IOException e) {
                System.out.println(e);
            }
        } 
    }

    private void processMessage(String input) {
        System.out.println("Message: " + input);
        String[] message = input.split(";");
        if (message[0].split(":")[1].trim().equalsIgnoreCase("messageTo")) {
            String sendTo = message[1].split(":")[1].trim();
            String body = message[2].split(":")[1].trim();
            register.sendTo(sendTo, body);
        }
    }

    public void send(String message) {
        out.println(message);
    }
}
