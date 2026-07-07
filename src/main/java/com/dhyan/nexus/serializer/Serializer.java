/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.serializer;

import com.dhyan.nexus.enums.PacketType;
import com.dhyan.nexus.packets.ErrorPacket;
import com.dhyan.nexus.packets.Packet;
import com.dhyan.nexus.packets.auth.LoginPacket;
import com.dhyan.nexus.packets.auth.LogoutPacket;
import com.dhyan.nexus.packets.auth.RegisterPacket;
import com.dhyan.nexus.packets.contacts.AddContactAcceptPacket;
import com.dhyan.nexus.packets.contacts.AddContactRequestPacket;
import com.dhyan.nexus.packets.messages.MessagePacket;
import com.dhyan.nexus.packets.messages.MessageStatusPacket;
import com.dhyan.nexus.packets.messages.TypingPacket;
import com.dhyan.nexus.packets.user.UserInfoPacket;
import com.dhyan.nexus.packets.user.UserStatusPacket;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class Serializer {
    public static <E extends Packet> String serialize(E packet) {
        StringBuilder xml = new StringBuilder("");
        xml.append("<packet>\n");
        
        String header = getHeader(packet.getType(), packet.getPacketId(), packet.getTimestamp());
        xml.append(header);
        
        String payload = getPayload(packet);
        xml.append(payload);
        
        xml.append("</packet>");
        return xml.toString();
    }
    
    
    // --- HELPERS ---
    private static String getHeader(PacketType type, int packetId, LocalDateTime timestamp) {
        return "\t<type>"
                + type
                + "</type>\n"
                + "\t<packetId>"
                + packetId
                + "</packetId>\n"
                + "\t<timestamp>"
                + timestamp
                + "</timestamp>\n";
    }
    
    private static <E extends Packet> String getPayload(E packet) {
        StringBuilder payload = new StringBuilder();
        payload.append("\t<payload>\n");
        String packetContents = getPacketContents(packet);
        payload.append(packetContents);
        payload.append("\t</payload>\n");
        return payload.toString();
    }
    
    private static <E extends Packet> String getPacketContents(E packet) {
        switch (packet.getType()) {
            case PacketType.LOGIN:
                return getLoginDetails((LoginPacket) packet);
            case PacketType.REGISTER:
                return getRegisterDetails((RegisterPacket) packet);
            case PacketType.LOGOUT:
                return getLogoutDetails((LogoutPacket) packet);
            case PacketType.MESSAGE:
                return getMessageDetails((MessagePacket) packet);
            case PacketType.MESSAGE_STATUS:
                return getMessageStatusDetails((MessageStatusPacket) packet);
            case PacketType.USER_INFO:
                return getUserInfoDetails((UserInfoPacket) packet);
            case PacketType.USER_STATUS:
                return getUserStatusDetails((UserStatusPacket) packet);
            case PacketType.TYPING:
                return getTypingDetails((TypingPacket) packet);
            case PacketType.ADD_CONTACT_ACCEPT:
                return getAddContactAcceptDetails((AddContactAcceptPacket) packet);
            case PacketType.ADD_CONTACT_REQUEST:
                return getAddContactRequestDetails((AddContactRequestPacket) packet);
            case PacketType.ERROR:
                return getErrorDetails((ErrorPacket) packet);
            default:
                throw new IllegalArgumentException("Unsupported packet type: " + packet.getType());
        }
    }
    
    private static String getLoginDetails(LoginPacket packet) {
        return "\t\t<email>"
                + packet.getEmail()
                + "</email>\n"
                + "\t\t<passwordHash>"
                + packet.getPasswordHash()
                + "</passwordHash>\n";
    }
    
    private static String getRegisterDetails(RegisterPacket packet) {
        return "\t\t<username>"
                + packet.getUsername()
                + "</username>\n"
                + "\t\t<email>"
                + packet.getEmail()
                + "</email>\n"
                + "\t\t<passwordHash>"
                + packet.getPasswordHash()
                + "</passwordHash>\n";
    }
    
    private static String getLogoutDetails(LogoutPacket packet) {
        return "";
    }
    private static String getMessageDetails(MessagePacket packet) {
        return "\t\t<messageId>"
                + packet.getMessageId()
                + "</messageId>\n"
                + "\t\t<receiverId>"
                + packet.getReceiverId()
                + "</receiverId>\n"
                + "\t\t<body>"
                + packet.getBody()
                + "</body>\n";
    }
    private static String getMessageStatusDetails(MessageStatusPacket packet) {
        return "\t\t<messageId>"
                + packet.getMessageId()
                + "</messageId>\n"
                + "\t\t<status>"
                + packet.getStatus()
                + "</status>\n";
    }
    private static String getUserInfoDetails(UserInfoPacket packet) {
        return "\t\t<userId>"
                + packet.getUserId()
                + "</userId>\n"
                + "\t\t<username>"
                + packet.getUsername()
                + "</username>\n"
                + "\t\t<bio>"
                + packet.getBio()
                + "</bio>\n"
                + "\t\t<profilePic>"
                + packet.getProfilePic()
                + "</profilePic>\n";
    }
    private static String getUserStatusDetails(UserStatusPacket packet) {
        if(packet.getLastSeen() == null)
            return "\t\t<userId>"
                    + packet.getUserId()
                    + "</userId>\n"
                    + "\t\t<status>"
                    + packet.getStatus()
                    + "</status>";
        return "\t\t<userId>"
                + packet.getUserId()
                + "<userId>\n"
                + "\t\t<status>"
                + packet.getStatus()
                + "</status>"
                + "\t\t<lastSeen>"
                + packet.getLastSeen()
                + "</lastSeen>\n";
    }
    private static String getTypingDetails(TypingPacket packet) {
        return "\t\t<receiverId>"
                + packet.getReceiverId()
                + "</receiverId>\n";
    }
    private static String getAddContactAcceptDetails(AddContactAcceptPacket packet) {
        return "\t\t<userId>"
                + packet.getUserId()
                + "</userId>\n";
    }
    private static String getAddContactRequestDetails(AddContactRequestPacket packet) {
        return "\t\t<receiverId>"
                + packet.getReceiverId()
                + "</receiverId>\n";
    }
    private static String getErrorDetails(ErrorPacket packet) {
        return "\t\t<code>"
                + packet.getCode()
                + "</code>\n"
                + "\t\t<message>"
                + packet.getMessage()
                + "</message>\n";
    }
}
