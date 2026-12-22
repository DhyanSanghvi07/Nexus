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
public class ContactAddedPacket extends Packet{
    private final int userId;
    private final String username;
    private final String bio;
    private final byte[] profilePic;

    public ContactAddedPacket(int userId, String username, String bio, byte[] profilePic, int packetId, LocalDateTime timestamp) {
        super(PacketType.CONTACT_ADDED, packetId, timestamp);
        this.userId = userId;
        this.username = username;
        this.bio = bio;
        this.profilePic = profilePic;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getBio() {
        return bio;
    }

    public byte[] getProfilePic() {
        return profilePic;
    }
    
    
}
