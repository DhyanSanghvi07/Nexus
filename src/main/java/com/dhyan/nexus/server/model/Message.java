/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server.model;

import com.dhyan.nexus.common.enums.MessageStatus;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */

public class Message {
    private final int messageId;
    private final int senderId;
    private final int receiverId;
    private final String body;
    private final MessageStatus status;
    private final LocalDateTime timestamp;

    private Message(Builder b) {
        this.messageId = b.messageId;
        this.senderId = b.senderId;
        this.receiverId = b.receiverId;
        this.body = b.body;
        this.status = b.status;
        this.timestamp = b.timestamp;
    }

    public int getMessageId() {
        return messageId;
    }

    public int getSenderId() {
        return senderId;
    }

    public int getReceiverId() {
        return receiverId;
    }

    public String getBody() {
        return body;
    }

    public MessageStatus getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Message{" + "messageId=" + messageId + ", senderId=" + senderId + ", receiverId=" + receiverId + ", body=" + body + ", status=" + status + ", timestamp=" + timestamp + '}';
    }
    
    public static class Builder {
        private int messageId;
        private int senderId;
        private int receiverId;
        private String body;
        private MessageStatus status;
        private LocalDateTime timestamp;

        public Builder(int senderId, int receiverId, String body, MessageStatus status, LocalDateTime timestamp) {
            if (senderId <= 0) {
                throw new IllegalArgumentException("Invalid senderId!");
            }

            if (receiverId <= 0) {
                throw new IllegalArgumentException("Invalid receiverId!");
            }
            
            if(body==null || body.trim().isBlank()) {
                throw new IllegalArgumentException("Body Required!");
            }
            
            if(status==null) {
                throw new IllegalArgumentException("Status Required!");
            }
            
            if(timestamp==null) {
                throw new IllegalArgumentException("Timestamp Required!");
            }
            
            this.senderId = senderId;
            this.receiverId = receiverId;
            this.body = body;
            this.status = status;
            this.timestamp = timestamp;
        }

        public Builder messageId(int messageId) {
            this.messageId = messageId;
            return this;
        }
        
        public Message build() {
            return new Message(this);
        }
    }
}
