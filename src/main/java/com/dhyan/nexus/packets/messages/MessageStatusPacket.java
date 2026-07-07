/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.packets.messages;

import com.dhyan.nexus.enums.MessageStatus;
import com.dhyan.nexus.enums.PacketType;
import com.dhyan.nexus.packets.Packet;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class MessageStatusPacket extends Packet {
    private final int messageId;
    private final MessageStatus status;

    public MessageStatusPacket(int messageId, MessageStatus status, int packetId, LocalDateTime timestamp) {
        super(PacketType.MESSAGE_STATUS, packetId, timestamp);
        this.messageId = messageId;
        this.status = status;
    }

    public int getMessageId() {
        return messageId;
    }

    public MessageStatus getStatus() {
        return status;
    }
}
