/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.packets.messages;

import com.dhyan.nexus.enums.PacketType;
import com.dhyan.nexus.packets.Packet;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class MessagePacket extends Packet {
    private final int messageId;
    private final int receiverId;
    private final String body;

    public MessagePacket(int messageId, int receiverId, String body, int packetId, LocalDateTime timestamp) {
        super(PacketType.MESSAGE, packetId, timestamp);
        this.messageId = messageId;
        this.receiverId = receiverId;
        this.body = body;
    }

    public int getMessageId() {
        return messageId;
    }

    public int getReceiverId() {
        return receiverId;
    }

    public String getBody() {
        return body;
    }
}
