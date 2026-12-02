/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server.dao;

import com.dhyan.nexus.server.dao.DAO;
import java.sql.SQLException;
import com.dhyan.nexus.server.model.User;
import com.dhyan.nexus.util.PasswordUtil;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class UserDAO extends DAO{
    public User login(String email, String passwordHash) throws SQLException {
        String sql = "SELECT * FROM users where email = ?;";
        System.out.println("password: " + passwordHash);
        try(PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, email);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    String securedHash = rs.getString("passwordHash");
                    System.out.println("securedHash: " + securedHash);
                    if(PasswordUtil.matches(passwordHash, securedHash)) {
                        return mapUser(rs);
                    }
                }
            }
        }
        return null;
    }
    
    public User register(String username, String email, String password) throws SQLException {
        if(emailExists(email)) return null;
        if(usernameExists(username)) return null;
        String sql = "INSERT INTO users (username, passwordHash, email) VALUES (?, ?, ?);" ;
        
        try(PreparedStatement ps = conn().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            String hash = PasswordUtil.hash(password);
            
            ps.setString(1, username);
            ps.setString(2, hash);
            ps.setString(3, email);
            
            ps.executeUpdate();
            
            try(ResultSet rs = ps.getGeneratedKeys()) {
                if(rs.next()) {
                    return new User.Builder(email, hash, username)
                            .id(rs.getInt(1))
                            .build();
                }
            }
        }
        return null;
    }
    
    public User findById(int userId) throws SQLException {
        String sql = "SELECT * FROM users WHERE userId = ?;";
        
        try(PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, userId);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    return mapUser(rs);
                }
            }
        }
        return null;
    }
    
    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM users WHERE username = ?;";
        
        try(PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, username);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    return mapUser(rs);
                }
            }
        }
        return null;
    }
    
    public void updateProfilePic(int userId, byte[] imageBytes) throws SQLException {
        String sql = "UPDATE users SET profilePic = ? WHERE userId = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setBytes(1, imageBytes);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }
    
    public void updateLastSeen(int userId, LocalDateTime lastSeen) throws SQLException {
        String sql = "UPDATE users SET lastSeen = ? WHERE userId = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(lastSeen));
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }
    
    public void updateBio(int userId, String bio) throws SQLException {
        String sql = "UPDATE users SET bio = ? WHERE userId = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, bio);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }
    
    public void updateUsername(int userId, String username) throws SQLException {
        String sql = "UPDATE users SET username = ? WHERE userId = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
    }
    
    public boolean emailExists(String email) throws SQLException {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
    
    public boolean usernameExists(String username) throws SQLException {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
    
    private User mapUser(ResultSet rs) throws SQLException {
        return new User.Builder(rs.getString("email"), rs.getString("passwordHash"), rs.getString("username"))
                        .id(rs.getInt("userId"))
                        .bio(rs.getString("bio"))
                        .profilePic(rs.getBytes("profilePic"))
                        .lastSeen(rs.getTimestamp("lastSeen") != null ? rs.getTimestamp("lastSeen").toLocalDateTime() : null)
                        .build();
    }
}
