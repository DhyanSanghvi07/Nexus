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
    
    public static void handle(Packet packet) {
        switch(packet.getType()) {
            case PacketType.LOGIN_RESPONSE:
                handleLoginResponse((LoginResponsePacket) packet);
                break;
            case PacketType.REGISTER_RESPONSE:
                handleRegisterResponse((RegisterResponsePacket) packet);
                break;
            case PacketType.MESSAGE:
                handleMessage((MessagePacket) packet);
                break;
            case PacketType.MESSAGE_STATUS:
                handleMessageStatus((MessageStatusPacket) packet);
                break;    
            case PacketType.USER_INFO:
                handleUserInfo((UserInfoPacket) packet);
                break;    
            case PacketType.USER_STATUS:
                handleUserStatus((UserStatusPacket) packet);
                break;    
            case PacketType.ADD_CONTACT_REQUEST:
                handleAddContactRequest((AddContactRequestPacket) packet);
                break;    
            case PacketType.ADD_CONTACT_ACCEPT:
                handleAddContactAccept((AddContactAcceptPacket) packet);
                break;
            case PacketType.ERROR:
                handleError((ErrorPacket) packet);
                break;
            case PacketType.TYPING:
                handleTyping((TypingPacket) packet);
                break;
        }
    }
    
    private static void handleLoginResponse(LoginResponsePacket packet) {}
    private static void handleRegisterResponse(RegisterResponsePacket packet) {}
    private static void handleMessage(MessagePacket packet) {}
    private static void handleMessageStatus(MessageStatusPacket packet) {}
    private static void handleUserInfo(UserInfoPacket packet) {}
    private static void handleUserStatus(UserStatusPacket packet) {}
    private static void handleAddContactRequest(AddContactRequestPacket packet) {}
    private static void handleAddContactAccept(AddContactAcceptPacket packet) {}
    private static void handleError(ErrorPacket packet) {}
    private static void handleTyping(TypingPacket packet) {}
}
