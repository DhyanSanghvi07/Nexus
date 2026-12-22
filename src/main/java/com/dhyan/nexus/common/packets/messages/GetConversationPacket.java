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
public class GetConversationPacket extends Packet {
    private final String otherUsername;

    public GetConversationPacket(String otherUsername, int packetId, LocalDateTime timestamp) {
        super(PacketType.GET_CONVERSATION, packetId, timestamp);
        this.otherUsername = otherUsername;
    }

    public String getOtherUsername() {
        return otherUsername;
    }
}
