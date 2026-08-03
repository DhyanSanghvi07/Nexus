/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server;

import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.packets.Packet;
import com.dhyan.nexus.common.packets.ErrorPacket;
import com.dhyan.nexus.common.packets.auth.LoginPacket;
import com.dhyan.nexus.common.packets.auth.RegisterPacket;
import com.dhyan.nexus.common.packets.contacts.AddContactAcceptPacket;
import com.dhyan.nexus.common.packets.contacts.AddContactRequestPacket;
import com.dhyan.nexus.common.packets.messages.MessagePacket;
import com.dhyan.nexus.common.packets.messages.MessageStatusPacket;
import com.dhyan.nexus.common.packets.messages.TypingPacket;
import com.dhyan.nexus.common.packets.user.UserInfoPacket;
import com.dhyan.nexus.common.packets.user.UserStatusPacket;

/**
 *
 * @author Admin
 */
public class ServerPacketHandler {
    public static void handle(Packet packet, ClientHandler clientHandler, ClientRegistry registry) {
        switch(packet.getType()) {
            case PacketType.LOGIN:
                handleLogin((LoginPacket) packet, clientHandler, registry);
                break;
            case PacketType.REGISTER:
                handleRegister((RegisterPacket) packet, clientHandler, registry);
                break;
            case PacketType.MESSAGE:
                handleMessage((MessagePacket) packet, clientHandler, registry);
                break;
            case PacketType.MESSAGE_STATUS:
                handleMessageStatus((MessageStatusPacket) packet, clientHandler, registry);
                break;    
            case PacketType.USER_INFO:
                handleUserInfo((UserInfoPacket) packet, clientHandler, registry);
                break;    
            case PacketType.USER_STATUS:
                handleUserStatus((UserStatusPacket) packet, clientHandler, registry);
                break;    
            case PacketType.ADD_CONTACT_REQUEST:
                handleAddContactRequest((AddContactRequestPacket) packet, clientHandler, registry);
                break;    
            case PacketType.ADD_CONTACT_ACCEPT:
                handleAddContactAccept((AddContactAcceptPacket) packet, clientHandler, registry);
                break;
            case PacketType.ERROR:
                handleError((ErrorPacket) packet, clientHandler, registry);
                break;
            case PacketType.TYPING:
                handleTyping((TypingPacket) packet, clientHandler, registry);
                break;
        }
    }
        
    private static void handleLogin(LoginPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received LoginPacket packet");
    }
    private static void handleRegister(RegisterPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received RegisterPacket packet");
    }
    private static void handleMessage(MessagePacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received MessagePacket packet");
    }
    private static void handleMessageStatus(MessageStatusPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received MessageStatusPacket packet");
    }
    private static void handleUserInfo(UserInfoPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received UserInfoPacket packet");
    }
    private static void handleUserStatus(UserStatusPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received UserStatusPacket packet");
    }
    private static void handleAddContactRequest(AddContactRequestPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received AddContactRequestPacket packet");
    }
    private static void handleAddContactAccept(AddContactAcceptPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received AddContactAcceptPacket packet");
    }
    private static void handleError(ErrorPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received ErrorPacket packet");
    }
    private static void handleTyping(TypingPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received TypingPacket packet");
    }
}
