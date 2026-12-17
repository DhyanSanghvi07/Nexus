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
    private final String username;

    public AddContactRequestPacket(String username, int packetId, LocalDateTime timestamp) {
        super(PacketType.ADD_CONTACT_REQUEST, packetId, timestamp);
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
