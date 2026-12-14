/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client;

import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.packets.ErrorPacket;
import com.dhyan.nexus.common.packets.Packet;
import com.dhyan.nexus.common.packets.auth.LoginResponsePacket;
import com.dhyan.nexus.common.packets.auth.RegisterResponsePacket;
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
public class ClientPacketHandler {
    
    private ClientPacketHandler() {}
    
    public static void handle(Packet packet, Client client) {
        switch(packet.getType()) {
            case PacketType.LOGIN_RESPONSE:
                handleLoginResponse((LoginResponsePacket) packet, client);
                break;
            case PacketType.REGISTER_RESPONSE:
                handleRegisterResponse((RegisterResponsePacket) packet, client);
                break;
            case PacketType.MESSAGE:
                handleMessage((MessagePacket) packet, client);
                break;
            case PacketType.MESSAGE_STATUS:
                handleMessageStatus((MessageStatusPacket) packet, client);
                break;    
            case PacketType.USER_INFO:
                handleUserInfo((UserInfoPacket) packet, client);
                break;    
            case PacketType.USER_STATUS:
                handleUserStatus((UserStatusPacket) packet, client);
                break;    
            case PacketType.ADD_CONTACT_REQUEST:
                handleAddContactRequest((AddContactRequestPacket) packet, client);
                break;    
            case PacketType.ADD_CONTACT_ACCEPT:
                handleAddContactAccept((AddContactAcceptPacket) packet, client);
                break;
            case PacketType.ERROR:
                handleError((ErrorPacket) packet, client);
                break;
            case PacketType.TYPING:
                handleTyping((TypingPacket) packet, client);
                break;
            default:
                System.out.println("Invalid Packet");
        }
    }
    
    private static void handleLoginResponse(LoginResponsePacket packet, Client client) {
        if(client != null)
            client.loginSuccessful(packet.getUserInfo());
    }
    private static void handleRegisterResponse(RegisterResponsePacket packet, Client client) {
        if(client != null)
            client.registerSuccessful(packet.getUserInfo());
    }
    private static void handleMessage(MessagePacket packet, Client client) {}
    private static void handleMessageStatus(MessageStatusPacket packet, Client client) {}
    private static void handleUserInfo(UserInfoPacket packet, Client client) {}
    private static void handleUserStatus(UserStatusPacket packet, Client client) {}
    private static void handleAddContactRequest(AddContactRequestPacket packet, Client client) {}
    private static void handleAddContactAccept(AddContactAcceptPacket packet, Client client) {}
    private static void handleError(ErrorPacket packet, Client client) {
        if(packet.getCode() == 401) {
            client.displayLoginError("Invalid Credentials, Try Again!");
        } else if(packet.getCode() == 402) {
            client.displayRegisterError("Invalid Credentials, Try Again!");
        }
    }
    private static void handleTyping(TypingPacket packet, Client client) {}
}
