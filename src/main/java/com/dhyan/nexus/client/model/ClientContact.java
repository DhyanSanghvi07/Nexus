/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client.model;

import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class ClientContact {
    private final int userId;
    private final String username;
    private final String bio;
    private final byte[] profilePic;
    private final boolean online;
    private final LocalDateTime lastSeen;

    private ClientContact(Builder b) {
        this.userId = b.userId;
        this.username = b.username;
        this.bio = b.bio;
        this.profilePic = b.profilePic;
        this.online = b.online;
        this.lastSeen = b.lastSeen;
    }

    public int getUserId() {
        return userId;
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

    public boolean isOnline() {
        return online;
    }

    public LocalDateTime getLastSeen() {
        return lastSeen;
    }

    @Override
    public String toString() {
        return "Contact{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", bio='" + bio + '\'' +
                ", online=" + online +
                ", lastSeen=" + lastSeen +
                '}';
    }

    public static class Builder {
        private final int userId;
        private final String username;
        private String bio = "";
        private byte[] profilePic;
        private boolean online;
        private LocalDateTime lastSeen;

        public Builder(int userId, String username) {
            if (userId <= 0) {
                throw new IllegalArgumentException("Invalid userId!");
            }

            if (username == null || username.isBlank()) {
                throw new IllegalArgumentException("Username required!");
            }

            this.userId = userId;
            this.username = username;
        }

        public Builder bio(String bio) {
            this.bio = bio;
            return this;
        }

        public Builder profilePic(byte[] profilePic) {
            this.profilePic = profilePic;
            return this;
        }

        public Builder online(boolean online) {
            this.online = online;
            return this;
        }

        public Builder lastSeen(LocalDateTime lastSeen) {
            this.lastSeen = lastSeen;
            return this;
        }

        public ClientContact build() {
            return new ClientContact(this);
        }
    }
}
