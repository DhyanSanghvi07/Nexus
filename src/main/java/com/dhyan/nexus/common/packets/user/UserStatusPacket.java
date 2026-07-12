/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.common.packets.user;

import com.dhyan.nexus.common.enums.PacketType;
import java.time.LocalDateTime;
import com.dhyan.nexus.common.enums.UserStatus;
import com.dhyan.nexus.common.packets.Packet;

/**
 *
 * @author Admin
 */
public class UserStatusPacket extends Packet {
    private final int userId;
    private final UserStatus status;
    private final LocalDateTime lastSeen;

    public UserStatusPacket(int userId, UserStatus status, LocalDateTime lastSeen, int packetId, LocalDateTime timestamp) {
        super(PacketType.USER_STATUS, packetId, timestamp);
        this.userId = userId;
        this.status = status;
        if(status == UserStatus.ONLINE && lastSeen!=null)
            throw new IllegalArgumentException("User cannot have the lastSeen property when they are online!");
        this.lastSeen = lastSeen;
    }

    public int getUserId() {
        return userId;
    }

    public UserStatus getStatus() {
        return status;
    }

    public LocalDateTime getLastSeen() {
        return lastSeen;
    }    
}
