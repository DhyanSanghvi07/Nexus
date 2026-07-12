/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server.model;

import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class User {
    private final int id;
    private final String username;
    private final String passwordHash;
    private final String email;
    private final String bio;
    private final byte[] profilePic;
    private final LocalDateTime lastSeen;

    public int getId() {
        return id;
    }

    public String getUserName() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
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

    @Override
    public String toString() {
        return "User{" + "id=" + id + ", username=" + username + ", email=" + email + ", bio=" + bio + ", lastSeen=" + lastSeen + '}';
    }

    
    private User(Builder b) {
        this.id = b.id;
        this.username = b.username;
        this.passwordHash = b.passwordHash;
        this.email = b.email;
        this.bio = b.bio;
        this.profilePic = b.profilePic;
        this.lastSeen = b.lastSeen;
    }
    
    public static class Builder {
        private int id;
        private String username;
        private String passwordHash;
        private String email;
        private String bio = "";
        private byte[] profilePic = null;
        private LocalDateTime lastSeen = null;
        
        public Builder(String email, String passwordHash, String username) {
            if(username==null || username.trim().isBlank()) {
                throw new IllegalArgumentException("UserName Required!");
            }
            
            if(passwordHash==null || passwordHash.trim().isBlank()) {
                throw new IllegalArgumentException("Password Required!");
            }
            
            if(email==null || email.trim().isBlank()) {
                throw new IllegalArgumentException("Email Required!");
            }
            
            this.username = username;
            this.passwordHash = passwordHash;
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
}