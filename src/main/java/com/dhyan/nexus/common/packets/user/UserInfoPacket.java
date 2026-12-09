/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.common.packets.user;

import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.packets.Packet;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class UserInfoPacket extends Packet{
    private final int userId;
    private final String email;
    private final String username;
    private final String bio;
    private final byte[] profilePic;
    private final LocalDateTime lastSeen;

    public UserInfoPacket(int userId, String email, String username, String bio, byte[] profilePic, int packetId, LocalDateTime timestamp) {
        super(PacketType.USER_INFO, packetId, timestamp);
        this.userId = userId;
        this.email = email;
        this.username = username;
        this.bio = bio;
        this.profilePic = profilePic;
        this.lastSeen = timestamp;
    }

    public int getUserId() {
        return userId;
    }
    
    public String getEmail() {
        return email;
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
    
    public LocalDateTime getLastSeen() {
        return lastSeen;
    }
}
