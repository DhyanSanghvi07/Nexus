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
    private final String receiverUserName;
    private final String body;

    public MessagePacket(int messageId, String receiverUserName, String body, int packetId, LocalDateTime timestamp) {
        super(PacketType.MESSAGE, packetId, timestamp);
        this.messageId = messageId;
        this.receiverUserName = receiverUserName;
        this.body = body;
    }

    public int getMessageId() {
        return messageId;
    }

    public String getReceiverUserName() {
        return receiverUserName;
    }

    public String getBody() {
        return body;
    }
}
