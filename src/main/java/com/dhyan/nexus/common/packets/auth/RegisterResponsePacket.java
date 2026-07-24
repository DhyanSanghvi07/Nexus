/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.common.packets.auth;

import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.packets.Packet;
import com.dhyan.nexus.common.packets.user.UserInfoPacket;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class RegisterResponsePacket extends Packet {
    private final UserInfoPacket userInfo;

    public RegisterResponsePacket(int packetId, LocalDateTime timestamp, UserInfoPacket userInfo) {
        super(PacketType.REGISTER_RESPONSE, packetId, timestamp);
        this.userInfo = userInfo;
    }

    public UserInfoPacket getUserInfo() {
        return userInfo;
    }
}
