/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.common.packets.contacts;

import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.packets.Packet;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class AddContactRequestPacket extends Packet{
    private final int receiverId;

    public AddContactRequestPacket(int receiverId, int packetId, LocalDateTime timestamp) {
        super(PacketType.ADD_CONTACT_REQUEST, packetId, timestamp);
        this.receiverId = receiverId;
    }

    public int getReceiverId() {
        return receiverId;
    }
}
