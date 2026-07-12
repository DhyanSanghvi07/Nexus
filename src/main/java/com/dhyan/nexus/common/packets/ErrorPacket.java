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
public class ErrorPacket extends Packet{
    private final int code;
    private final String message;

    public ErrorPacket(int code, String message, int packetId, LocalDateTime timestamp) {
        super(PacketType.ERROR, packetId, timestamp);
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
