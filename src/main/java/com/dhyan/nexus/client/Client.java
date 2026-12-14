/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client;

import com.dhyan.nexus.client.model.Contact;
import com.dhyan.nexus.common.packets.Packet;
import com.dhyan.nexus.common.packets.user.UserInfoPacket;
import com.dhyan.nexus.ui.Login;
import com.dhyan.nexus.ui.MainFrame;
import java.io.IOException;
import java.net.Socket;
import com.dhyan.nexus.client.model.User;
import com.dhyan.nexus.ui.Register;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class Client {
    private static final String HOST = "localhost";
    private static final int PORT_NO = 2209;
    private Socket socket;
    private ClientReader reader;
    private ClientWriter writer;
    private Thread tReader;
    private Login loginFrame;
    private Register registerFrame;
    private MainFrame mainFrame;
    private User user;
    private List<Contact> dummy = new ArrayList<>(List.of(
        new Contact.Builder(1, "Dhyan").bio("Yellow").online(true).build(),
        new Contact.Builder(2, "Unnati").bio("Sleeping").online(false).build(),
        new Contact.Builder(3, "Falu").bio("Travelling").online(true).build(),
        new Contact.Builder(4, "Dharmesh").bio("Working!!").online(false).build()
    ));
            
    public void connect() {
        try {
            socket = new Socket(HOST, PORT_NO);
            reader = new ClientReader(socket, this);
            tReader = new Thread(reader);
            tReader.start();
            writer = new ClientWriter(socket);
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    public void disconnect() {
        try{
            if(socket != null && !socket.isClosed()) {
                writer.close();
                socket.close();
            }
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    public void sendPacket(Packet packet) {
        writer.send(packet);
    }

    public boolean isConnected() { return socket!=null && !this.socket.isClosed();}
    
    // Auth
    public void setRegisterFrame(Register registerFrame) { this.registerFrame = registerFrame; }
    public Register getRegisterFrame() { return registerFrame; }
    public void setLoginFrame(Login loginFrame) { this.loginFrame = loginFrame; }
    public Login getLoginFrame() { return loginFrame; }
    public void setMainFrame(MainFrame mainFrame) { this.mainFrame = mainFrame; }
    public MainFrame getMainFrame() { return mainFrame; }
    
    public void loginSuccessful(UserInfoPacket info) {
        this.user = User.parseUser(info);
        loginFrame.dispose();
        mainFrame = new MainFrame(this);
        mainFrame.setVisible(true);
    }
    
    public void registerSuccessful(UserInfoPacket info) {
        this.user = User.parseUser(info);
        registerFrame.dispose();
        mainFrame = new MainFrame(this);
        mainFrame.setVisible(true);
    }
    
    public void displayLoginError(String message) {
        loginFrame.showErrorMessage(message);
    }
    
    public void displayRegisterError(String message) {
        registerFrame.showErrorMessage(message);
    }
    
    // Contacts
    public List<Contact> getContacts(){
        user.setContacts(dummy);
        return new ArrayList<>(user.getContacts());
    }
}
