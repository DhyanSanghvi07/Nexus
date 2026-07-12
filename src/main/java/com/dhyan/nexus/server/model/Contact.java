/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server.model;

import com.dhyan.nexus.common.enums.ContactStatus;

/**
 *
 * @author Admin
 */
public class Contact {
    private final int contactId;
    private final int requesterId;
    private final int recipientId;
    private final ContactStatus status;

    private Contact(Builder b) {
        this.contactId = b.contactId;
        this.requesterId = b.requesterId;
        this.recipientId = b.recipientId;
        this.status = b.status;
    }

    public int getContactId() {
        return contactId;
    }

    public int getRequesterId() {
        return requesterId;
    }

    public int getRecipientId() {
        return recipientId;
    }

    public ContactStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Contact{" + "contactId=" + contactId + ", requesterId=" + requesterId + ", recipientId=" + recipientId + ", status=" + status + '}';
    }
    
    public static class Builder {
        private int contactId;
        private int requesterId;
        private int recipientId;
        private ContactStatus status;

        public Builder(int requesterId, int recipientId, ContactStatus status) {
            
            if (requesterId <= 0) {
                throw new IllegalArgumentException("Invalid receiverId!");
            }

            if (recipientId <= 0) {
                throw new IllegalArgumentException("Invalid recipientId!");
            }
            
            if(status==null) {
                throw new IllegalArgumentException("Status Required!");
            }
            
            if (requesterId == recipientId) {
                throw new IllegalArgumentException("Requester and recipient cannot be the same.");
            }
            
            this.requesterId = requesterId;
            this.recipientId = recipientId;
            this.status = status;
        }

        public Builder contactId(int contactId) {
            this.contactId = contactId;
            return this;
        }
        
        public Contact build() {
            return new Contact(this);
        }
        
    }
}
