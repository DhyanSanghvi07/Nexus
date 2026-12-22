/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client.model;

import com.dhyan.nexus.common.packets.user.UserInfoPacket;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class User {
    private final int id;
    private final String username;
    private final String email;
    private final String bio;
    private final byte[] profilePic;
    private final LocalDateTime lastSeen;
    private List<ClientContact> contacts;
    private List<ContactRequest> pendingRequests;

    public int getId() {
        return id;
    }

    public String getUserName() {
        return username;
    }

    public String getEmail() {
        return email;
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
    
    public List<ClientContact> getContacts() {
        return new ArrayList<>(this.contacts);
    }
    
    public void setContacts(List<ClientContact> contacts) {
        this.contacts = contacts == null ? new ArrayList<>() : new ArrayList<>(contacts);
    }
    
    public void addContact(ClientContact contact) {
        this.contacts.add(contact);
    }
    
    public void removeContact(int userId) {
        this.contacts.removeIf((contact) -> contact.getUserId() == userId);
    }
    
    public List<ContactRequest> getPendingRequests() {
        return new ArrayList<>(pendingRequests);
    }
    
    public void setPendingRequests(List<ContactRequest> requests) {
        this.pendingRequests = requests == null ? new ArrayList<>() : new ArrayList<>(requests);
    }
    
    public void addPendingRequest(ContactRequest request) {
        this.pendingRequests.add(request);
    }
    
    public void removePendingRequest(ContactRequest req) {
        this.pendingRequests.removeIf((request) -> request.getRequesterId() == req.getRequesterId());
    }
    
    @Override
    public String toString() {
        return "User{" + "id=" + id + ", username=" + username + ", email=" + email + ", bio=" + bio + ", lastSeen=" + lastSeen + '}';
    }

    
    private User(Builder b) {
        this.id = b.id;
        this.username = b.username;
        this.email = b.email;
        this.bio = b.bio;
        this.profilePic = b.profilePic;
        this.lastSeen = b.lastSeen;
        this.contacts = new ArrayList<>();
        this.pendingRequests = new ArrayList<>();
    }
    
    public static class Builder {
        private int id;
        private String username;
        private String email;
        private String bio = "";
        private byte[] profilePic = null;
        private LocalDateTime lastSeen = null;
        
        public Builder(String email, String username) {
            if(username==null || username.trim().isBlank()) {
                throw new IllegalArgumentException("UserName Required!");
            }
            
            if(email==null || email.trim().isBlank()) {
                throw new IllegalArgumentException("Email Required!");
            }
            
            this.username = username;
            this.email = email;
        }
        
        public Builder id(int id) {
            this.id = id;
            return this;
        }
        
        public Builder bio(String bio) {
            this.bio = bio;
            return this;
        }
        
        public Builder profilePic(byte[] profilePic) {
            this.profilePic = profilePic;
            return this;
        }
        
        public Builder lastSeen(LocalDateTime lastSeen) {
            this.lastSeen = lastSeen;
            return this;
        }
        
        public User build() {
            return new User(this);
        }
    }
    
    public static User parseUser(UserInfoPacket info) {
        return new User.Builder(info.getEmail(), info.getUsername())
                       .id(info.getUserId())
                       .bio(info.getBio())
                       .profilePic(info.getProfilePic())
                       .build();
    }
}