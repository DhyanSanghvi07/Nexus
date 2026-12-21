/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.common.packets.messages;

import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.packets.Packet;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class MessagePacket extends Packet {
    private final int messageId;
    private final String senderUsername;
    private final String receiverUsername;
    private final String body;

    public MessagePacket(int messageId, String senderUsername, String receiverUsername, String body, int packetId, LocalDateTime timestamp) {
        super(PacketType.MESSAGE, packetId, timestamp);
        this.messageId = messageId;
        this.senderUsername = senderUsername;
        this.receiverUsername = receiverUsername;
        this.body = body;
    }

    public int getMessageId() {
        return messageId;
    }

    public String getSenderUsername() {
        return senderUsername;
    }

    public String getReceiverUsername() {
        return receiverUsername;
    }

    public String getBody() {
        return body;
    }
}
