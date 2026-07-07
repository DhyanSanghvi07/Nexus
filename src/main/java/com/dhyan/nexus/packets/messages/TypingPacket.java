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
public class TypingPacket extends Packet{
    private final int receiverId;

    public TypingPacket(int receiverId, int packetId, LocalDateTime timestamp) {
        super(PacketType.TYPING, packetId, timestamp);
        this.receiverId = receiverId;
    }

    public int getReceiverId() {
        return receiverId;
    }
}
