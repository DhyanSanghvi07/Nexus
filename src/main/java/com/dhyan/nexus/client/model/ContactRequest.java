/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client.model;

/**
 *
 * @author Admin
 */
public class ContactRequest {
    private final int requesterId;
    private final int recipientId;
    private final String requesterUsername;
    private final byte[] requesterProfilePic;

    public ContactRequest(int requesterId, int recipientId, String requesterUsername, byte[] requesterProfilePic) {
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
