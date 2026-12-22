/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.common.serializer;

import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.packets.ErrorPacket;
import com.dhyan.nexus.common.packets.Packet;
import com.dhyan.nexus.common.packets.auth.LoginPacket;
import com.dhyan.nexus.common.packets.auth.LoginResponsePacket;
import com.dhyan.nexus.common.packets.auth.LogoutPacket;
import com.dhyan.nexus.common.packets.auth.RegisterPacket;
import com.dhyan.nexus.common.packets.auth.RegisterResponsePacket;
import com.dhyan.nexus.common.packets.contacts.AddContactAcceptPacket;
import com.dhyan.nexus.common.packets.contacts.AddContactDeclinePacket;
import com.dhyan.nexus.common.packets.contacts.AddContactRequestPacket;
import com.dhyan.nexus.common.packets.contacts.ContactAddedPacket;
import com.dhyan.nexus.common.packets.contacts.ContactRequestReceivedPacket;
import com.dhyan.nexus.common.packets.messages.GetConversationPacket;
import com.dhyan.nexus.common.packets.messages.MessagePacket;
import com.dhyan.nexus.common.packets.messages.MessageStatusPacket;
import com.dhyan.nexus.common.packets.messages.TypingPacket;
import com.dhyan.nexus.common.packets.user.UserInfoPacket;
import com.dhyan.nexus.common.packets.user.UserStatusPacket;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class Serializer {
    public static <E extends Packet> String serialize(E packet) {
        StringBuilder xml = new StringBuilder("");
        xml.append("<packet>");
        
        String header = getHeader(packet.getType(), packet.getPacketId(), packet.getTimestamp());
        xml.append(header);
        
        String payload = getPayload(packet);
        xml.append(payload);
        
        xml.append("</packet>");
        return xml.toString();
    }
    
    
    // --- HELPERS ---
    private static String getHeader(PacketType type, int packetId, LocalDateTime timestamp) {
        return "<type>"
                + type
                + "</type>"
                + "<packetId>"
                + packetId
                + "</packetId>"
                + "<timestamp>"
                + timestamp
                + "</timestamp>";
    }
    
    private static <E extends Packet> String getPayload(E packet) {
        StringBuilder payload = new StringBuilder();
        payload.append("<payload>");
        String packetContents = getPacketContents(packet);
        payload.append(packetContents);
        payload.append("</payload>");
        return payload.toString();
    }
    
    private static <E extends Packet> String getPacketContents(E packet) {
        switch (packet.getType()) {
            case PacketType.LOGIN:
                return getLoginDetails((LoginPacket) packet);
            case PacketType.LOGIN_RESPONSE:
                return getLoginResponseDetails((LoginResponsePacket) packet);
            case PacketType.REGISTER:
                return getRegisterDetails((RegisterPacket) packet);
            case PacketType.REGISTER_RESPONSE:
                return getRegisterResponseDetails((RegisterResponsePacket) packet);
            case PacketType.LOGOUT:
                return getLogoutDetails((LogoutPacket) packet);
            case PacketType.MESSAGE:
                return getMessageDetails((MessagePacket) packet);
            case PacketType.MESSAGE_STATUS:
                return getMessageStatusDetails((MessageStatusPacket) packet);
            case PacketType.GET_CONVERSATION:
                return getGetConversationDetails((GetConversationPacket) packet);
            case PacketType.USER_INFO:
                return getUserInfoDetails((UserInfoPacket) packet);
            case PacketType.USER_STATUS:
                return getUserStatusDetails((UserStatusPacket) packet);
            case PacketType.TYPING:
                return getTypingDetails((TypingPacket) packet);
            case PacketType.ADD_CONTACT_ACCEPT:
                return getAddContactAcceptDetails((AddContactAcceptPacket) packet);
            case PacketType.ADD_CONTACT_DECLINE:
                return getAddContactDeclineDetails((AddContactDeclinePacket) packet);
            case PacketType.ADD_CONTACT_REQUEST:
                return getAddContactRequestDetails((AddContactRequestPacket) packet);
            case PacketType.CONTACT_REQUEST_RECEIVED_PACKET:
                return getContactRequestReceivedDetailes((ContactRequestReceivedPacket) packet);
            case PacketType.CONTACT_ADDED:
                return getContactAddedDetails((ContactAddedPacket) packet);
            case PacketType.ERROR:
                return getErrorDetails((ErrorPacket) packet);
            default:
                throw new IllegalArgumentException("Unsupported packet type: " + packet.getType());
        }
    }
    
    private static String getLoginDetails(LoginPacket packet) {
        return "<email>"
                + packet.getEmail()
                + "</email>"
                + "<passwordHash>"
                + packet.getPasswordHash()
                + "</passwordHash>";
    }
    
    private static String getLoginResponseDetails(LoginResponsePacket packet) {
        return getUserInfoDetails(packet.getUserInfo());
    }
    
    private static String getRegisterDetails(RegisterPacket packet) {
        return "<username>"
                + packet.getUsername()
                + "</username>"
                + "<email>"
                + packet.getEmail()
                + "</email>"
                + "<passwordHash>"
                + packet.getPasswordHash()
                + "</passwordHash>";
    }
    private static String getRegisterResponseDetails(RegisterResponsePacket packet) {
        return getUserInfoDetails(packet.getUserInfo());
    }
    private static String getLogoutDetails(LogoutPacket packet) {
        return "";
    }
    private static String getMessageDetails(MessagePacket packet) {
        return "<messageId>"
                + packet.getMessageId()
                + "</messageId>"
                + "<senderUsername>"
                + packet.getSenderUsername()
                + "</senderUsername>"
                + "<receiverUsername>"
                + packet.getReceiverUsername()
                + "</receiverUsername>"
                + "<body>"
                + packet.getBody().replace("\r", "").replace("\n", "\\n")
                + "</body>";
    }
    private static String getMessageStatusDetails(MessageStatusPacket packet) {
        return "<messageId>"
                + packet.getMessageId()
                + "</messageId>"
                + "<status>"
                + packet.getStatus()
                + "</status>";
    }
    private static String getGetConversationDetails(GetConversationPacket packet) {
        return "<otherUsername>"
                + packet.getOtherUsername()
                + "</otherUsername>";
    }
    private static String getUserInfoDetails(UserInfoPacket packet) {
        return "<userId>"
                + packet.getUserId()
                + "</userId>"
                + "<email>"
                + packet.getEmail()
                + "</email>"
                + "<username>"
                + packet.getUsername()
                + "</username>"
                + "<bio>"
                + packet.getBio()
                + "</bio>"
                + "<profilePic>"
                + packet.getProfilePic()
                + "</profilePic>";
    }
    private static String getUserStatusDetails(UserStatusPacket packet) {
        return "<userId>"
                + packet.getUserId()
                + "</userId>"
                + "<status>"
                + packet.getStatus()
                + "</status>"
                + "<lastSeen>"
                + packet.getLastSeen()
                + "</lastSeen>";
    }
    private static String getTypingDetails(TypingPacket packet) {
        return "<receiverId>"
                + packet.getReceiverId()
                + "</receiverId>";
    }
    private static String getAddContactAcceptDetails(AddContactAcceptPacket packet) {
        return "<userId>"
                + packet.getUserId()
                + "</userId>";
    }
    private static String getAddContactDeclineDetails(AddContactDeclinePacket packet) {
        return "<userId>"
                + packet.getUserId()
                + "</userId>";
    }
    private static String getAddContactRequestDetails(AddContactRequestPacket packet) {
        return "<username>"
                + packet.getUsername()
                + "</username>";
    }
    private static String getContactRequestReceivedDetailes(ContactRequestReceivedPacket packet) {
        return "<requesterId>"
                + packet.getRequesterId()
                + "</requesterId>"
                + "<recipientId>"
                + + packet.getRecipientId()
                + "</recipientId>"
                + "<requesterUsername>"
                + packet.getRequesterUsername()
                + "</requesterUsername>"
                + "<requesterProfilePic>"
                + packet.getRequesterProfilePic()
                + "</requesterProfilePic>";
    }
    private static String getContactAddedDetails(ContactAddedPacket packet) {
        return "<userId>"
                + packet.getUserId()
                + "</userId>"
                + "<username>"
                + packet.getUsername()
                + "</username>"
                + "<bio>"
                + packet.getBio()
                + "</bio>"
                + "<profilePic>"
                + packet.getProfilePic()
                + "</profilePic>";
    }
    private static String getErrorDetails(ErrorPacket packet) {
        return "<code>"
                + packet.getCode()
                + "</code>"
                + "<message>"
                + packet.getMessage()
                + "</message>";
    }
}
