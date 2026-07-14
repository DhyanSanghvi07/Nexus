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
import com.dhyan.nexus.util.PasswordUtil;

/**
 *
 * @author Admin
 */
public class ClientWorkHandler {
    private ClientWorkHandler() {}
    
    public static String handleLogin(String email, String password) {
        String passwordHash = PasswordUtil.hash(password);
        return Serializer.serialize(new LoginPacket(0, null, email, passwordHash));
    }
    
    public static String handleRegister(String username, String email, String password) {
        String passwordHash = PasswordUtil.hash(password);
        return Serializer.serialize(new RegisterPacket(email, passwordHash, username, 0, null));
    }
    
    public static String handleLogout() {
        return Serializer.serialize(new LogoutPacket(0, null));
    }
    
    public static String handleMessage(String userName, String body) {
        return Serializer.serialize(new MessagePacket(0, userName, body, 0, null));
    }
}
