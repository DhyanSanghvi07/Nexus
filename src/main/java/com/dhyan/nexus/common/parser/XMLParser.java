/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.common.parser;

import com.dhyan.nexus.common.enums.MessageStatus;
import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.enums.UserStatus;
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
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Admin
 */
public class XMLParser {
    private XMLParser() {}
    
    private static final Map<PacketType, String> packetRegex = new HashMap<>() {{
        put(PacketType.LOGIN, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<email>(.*?)</email>\\s*"
                                                + "<passwordHash>(.*?)</passwordHash>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.LOGIN_RESPONSE, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<userId>(.*?)</userId>\\s*"
                                                + "<email>(.*?)</email>\\s*"
                                                + "<username>(.*?)</username>\\s*"
                                                + "<bio>(.*?)</bio>\\s*"
                                                + "<profilePic>(.*?)</profilePic>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.REGISTER, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<username>(.*?)</username>\\s*"
                                                + "<email>(.*?)</email>\\s*"
                                                + "<passwordHash>(.*?)</passwordHash>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.REGISTER_RESPONSE, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<userId>(.*?)</userId>\\s*"
                                                + "<email>(.*?)</email>\\s*"
                                                + "<username>(.*?)</username>\\s*"
                                                + "<bio>(.*?)</bio>\\s*"
                                                + "<profilePic>(.*?)</profilePic>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.LOGOUT, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.MESSAGE, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<messageId>(.*?)</messageId>\\s*"
                                                + "<senderUsername>(.*?)</senderUsername>\\s*"
                                                + "<receiverUsername>(.*?)</receiverUsername>\\s*"
                                                + "<body>(.*?)</body>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.MESSAGE_STATUS, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<messageId>(.*?)</messageId>\\s*"
                                                + "<status>(.*?)</status>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.GET_CONVERSATION, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<otherUsername>(.*?)</otherUsername>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.USER_INFO, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<userId>(.*?)</userId>\\s*"
                                                + "<email>(.*?)</email>\\s*"
                                                + "<username>(.*?)</username>\\s*"
                                                + "<bio>(.*?)</bio>\\s*"
                                                + "<profilePic>(.*?)</profilePic>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.USER_STATUS, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<userId>(.*?)</userId>\\s*"
                                                + "<status>(.*?)</status>\\s*"
                                                + "<lastSeen>(.*?)</lastSeen>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.TYPING, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<username>(.*?)</username>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.ADD_CONTACT_ACCEPT, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<userId>(.*?)</userId>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.ADD_CONTACT_DECLINE, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<userId>(.*?)</userId>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.ADD_CONTACT_REQUEST, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<username>(.*?)</username>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.CONTACT_REQUEST_RECEIVED_PACKET, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<requesterId>(.*?)</requesterId>\\s*"
                                                + "<recipientId>(.*?)</recipientId>\\s*"
                                                + "<requesterUsername>(.*?)</requesterUsername>\\s*"
                                                + "<requesterProfilePic>(.*?)</requesterProfilePic>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.CONTACT_ADDED, "<packet>\\s*"
                                    + "<type>(.*?)</type>\\s*"
                                    + "<packetId>(.*?)</packetId>\\s*"
                                    + "<timestamp>(.*?)</timestamp>\\s*"
                                    + "<payload>\\s*"
                                        + "<userId>(.*?)</userId>\\s*"
                                        + "<username>(.*?)</username>\\s*"
                                        + "<bio>(.*?)</bio>\\s*"
                                        + "<profilePic>(.*?)</profilePic>\\s*"
                                    + "</payload>\\s*"
                                    + "</packet>");
        put(PacketType.ERROR, "<packet>\\s*"
                                            + "<type>(.*?)</type>\\s*"
                                            + "<packetId>(.*?)</packetId>\\s*"
                                            + "<timestamp>(.*?)</timestamp>\\s*"
                                            + "<payload>\\s*"
                                                + "<code>(.*?)</code>\\s*"
                                                + "<message>(.*?)</message>\\s*"
                                            + "</payload>\\s*"
                                    + "</packet>");
    }};
    
    public static Packet parse(String xml) {
        return getPacket(xml);
    }
    
    private static Packet getPacket(String xml) {
        PacketType type = getPacketType(xml);
        String regex = packetRegex.get(type);
        Pattern pattern = Pattern.compile(regex, Pattern.DOTALL);
        Matcher matcher = pattern.matcher(xml);
        
        return getTypeOfPacketObject(matcher, xml);
    }
    
    private static PacketType getPacketType(String xml) {
        String regex = "<type>(.*?)</type>";
        Pattern pattern = Pattern.compile(regex, Pattern.DOTALL);
        Matcher matcher = pattern.matcher(xml);
        if (matcher.find())
            return PacketType.valueOf(matcher.group(1));
        throw new IllegalArgumentException("Invalid Packet no type attribute available!!");
    }
    
    private static Packet getTypeOfPacketObject(Matcher matcher, String xml) {
        if (!matcher.find()) {
            throw new IllegalArgumentException(
                "Invalid XML for packet type: " + getPacketType(xml)
                + "\nReceived XML: " + xml
            );
        }
        String type = matcher.group(1);
        int packetId = Integer.parseInt(matcher.group(2));
        LocalDateTime timestamp =  LocalDateTime.parse(matcher.group(3));
        switch(PacketType.valueOf(type)) {
            case PacketType.LOGIN:
                return new LoginPacket(packetId, timestamp, matcher.group(4), matcher.group(5));
            case PacketType.LOGIN_RESPONSE:
                return new LoginResponsePacket(packetId, timestamp, new UserInfoPacket(Integer.parseInt(matcher.group(4)), matcher.group(5), matcher.group(6), matcher.group(7), matcher.group(8).getBytes(), packetId, timestamp));
            case PacketType.REGISTER:
                return new RegisterPacket(matcher.group(5), matcher.group(6), matcher.group(4), packetId, timestamp);
            case PacketType.REGISTER_RESPONSE:
                return new RegisterResponsePacket(packetId, timestamp, new UserInfoPacket(Integer.parseInt(matcher.group(4)), matcher.group(5), matcher.group(6), matcher.group(7), matcher.group(8).getBytes(), packetId, timestamp));
            case PacketType.LOGOUT:
                return new LogoutPacket(packetId, timestamp);
            case PacketType.MESSAGE:
                return new MessagePacket(Integer.parseInt(matcher.group(4)), matcher.group(5), matcher.group(6), matcher.group(7).replace("\\n", "\n"), packetId, timestamp);
            case PacketType.MESSAGE_STATUS:
                return new MessageStatusPacket(Integer.parseInt(matcher.group(4)), MessageStatus.valueOf(matcher.group(5)), packetId, timestamp);
            case PacketType.GET_CONVERSATION:
                return new GetConversationPacket(matcher.group(4), packetId, timestamp);
            case PacketType.USER_INFO:
                return new UserInfoPacket(Integer.parseInt(matcher.group(4)), matcher.group(5), matcher.group(6), matcher.group(7), matcher.group(8).getBytes(), packetId, timestamp);
            case PacketType.USER_STATUS:
                if ("null".equals(matcher.group(6)))
                    return new UserStatusPacket(Integer.parseInt(matcher.group(4)), UserStatus.valueOf(matcher.group(5)), null, packetId, timestamp);
                return new UserStatusPacket(Integer.parseInt(matcher.group(4)), UserStatus.valueOf(matcher.group(5)), LocalDateTime.parse(matcher.group(6)), packetId, timestamp);
            case PacketType.TYPING:
                return new TypingPacket(Integer.parseInt(matcher.group(4)), packetId, timestamp);
            case PacketType.ADD_CONTACT_ACCEPT:
                return new AddContactAcceptPacket(Integer.parseInt(matcher.group(4)), packetId, timestamp);
            case PacketType.ADD_CONTACT_DECLINE:
                return new AddContactDeclinePacket(Integer.parseInt(matcher.group(4)), packetId, timestamp);
            case PacketType.ADD_CONTACT_REQUEST:
                return new AddContactRequestPacket(matcher.group(4), packetId, timestamp);
            case PacketType.CONTACT_REQUEST_RECEIVED_PACKET:
                return new ContactRequestReceivedPacket(Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), matcher.group(6), matcher.group(7).getBytes(), packetId, timestamp);
            case PacketType.CONTACT_ADDED:
                return new ContactAddedPacket(Integer.parseInt(matcher.group(4)), matcher.group(5), matcher.group(6), matcher.group(7).getBytes(), packetId, timestamp);
            case PacketType.ERROR:
                return new ErrorPacket(Integer.parseInt(matcher.group(4)), matcher.group(5), packetId, timestamp);
            default:
                throw new IllegalArgumentException("Invalid XML, there was no such type as " + type);
        }
    }
}
