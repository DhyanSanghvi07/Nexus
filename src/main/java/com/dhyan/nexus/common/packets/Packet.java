/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.common.packets;

import com.dhyan.nexus.common.enums.PacketType;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public abstract class Packet {
    private final PacketType type;
    private final int packetId;
    private final LocalDateTime timestamp;

    protected Packet(PacketType type, int packetId, LocalDateTime timestamp) {
        this.type = type;
        this.packetId = packetId;
        this.timestamp = timestamp;
    }

    public PacketType getType() {
        return type;
    }

    public int getPacketId() {
        return packetId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
