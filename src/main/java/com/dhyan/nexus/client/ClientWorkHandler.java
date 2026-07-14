/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client;

import com.dhyan.nexus.common.packets.auth.LoginPacket;
import com.dhyan.nexus.common.packets.auth.LogoutPacket;
import com.dhyan.nexus.common.packets.auth.RegisterPacket;
import com.dhyan.nexus.common.packets.messages.MessagePacket;
import com.dhyan.nexus.common.serializer.Serializer;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class ClientWorkHandler {
    private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    private ClientWorkHandler() {}
    
    public static String handleLogin(String email, String password) {
        return Serializer.serialize(new LoginPacket(0, null, email, password));
    }
    
    public static String handleRegister(String username, String email, String password) {
        return Serializer.serialize(new RegisterPacket(email, password, username, 0, null));
    }
    
    public static String handleLogout() {
        return Serializer.serialize(new LogoutPacket(0, null));
    }
    
    public static String handleMessage(String userName, String body) {
        return Serializer.serialize(new MessagePacket(0, userName, body, 0, null));
    }
}
