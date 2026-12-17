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
public class ContactRequestReceivedPacket extends Packet{
    private final int requesterId;
    private final int recipientId;
    private final String requesterUsername;
    private final byte[] requesterProfilePic;

    public ContactRequestReceivedPacket(int requesterId, int recipientId, String requesterUsername, byte[] requesterProfilePic, int packetId, LocalDateTime timestamp) {
        super(PacketType.CONTACT_REQUEST_RECEIVED_PACKET, packetId, timestamp);
        this.requesterId = requesterId;
        this.recipientId = recipientId;
        this.requesterUsername = requesterUsername;
        this.requesterProfilePic = requesterProfilePic;
    }

    public int getRequesterId() {
        return requesterId;
    }

    public int getRecipientId() {
        return recipientId;
    }

    public String getRequesterUsername() {
        return requesterUsername;
    }

    public byte[] getRequesterProfilePic() {
        return requesterProfilePic;
    }
}
