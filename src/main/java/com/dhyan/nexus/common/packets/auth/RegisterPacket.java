/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.common.packets.auth;

import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.packets.Packet;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class RegisterPacket extends Packet {
    private final String email;
    private final String passwordHash;
    private final String username;

    public RegisterPacket(String email, String passwordHash, String username, int packetId, LocalDateTime timestamp) {
        super(PacketType.REGISTER, packetId, timestamp);
        this.email = email;
        this.passwordHash = passwordHash;
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getUsername() {
        return username;
    }
}
