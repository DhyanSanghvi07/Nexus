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
public class AddContactAcceptPacket extends Packet{
    private final int userId;

    public AddContactAcceptPacket(int userId, int packetId, LocalDateTime timestamp) {
        super(PacketType.ADD_CONTACT_ACCEPT, packetId, timestamp);
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }
}
