/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server.dao;

import com.dhyan.nexus.server.dao.DAO;
import com.dhyan.nexus.server.model.Message;
import com.dhyan.nexus.common.enums.MessageStatus;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class MessageDAO extends DAO {    
    public Message sendMessage(int senderId, int receiverId, String body, MessageStatus status) throws SQLException {
        String sql = "INSERT INTO messages(senderId, receiverId, body, status, timestamp) VALUES (?, ?, ?, ?, ?);";
        
        try(PreparedStatement ps = conn().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, senderId);
            ps.setInt(2, receiverId);
            ps.setString(3, body);
            ps.setString(4, status.name());
            ps.setTimestamp(5, Timestamp.valueOf(LocalDateTime.now()));
            
            ps.executeUpdate();
            
            try(ResultSet rs = ps.getGeneratedKeys()) {
                if(rs.next()) {
                    return new Message.Builder(senderId, receiverId, body, status, LocalDateTime.now())
                                      .messageId(rs.getInt(1))
                                      .build();
                }
            }
        }
        return null;
    }
    
    public Message findById(int messageId) throws SQLException {
        String sql = "SELECT * FROM messages WHERE messageId = ?;";
        
        try(PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, messageId);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    return mapMessage(rs);
                }
            }
        }
        return null;
    }
    
    public List<Message> getConversation(int userIdA, int userIdB) throws SQLException {
        String sql = "SELECT * FROM messages WHERE (senderId = ? AND receiverId = ?) OR (senderId = ? AND receiverId = ?) ORDER BY timestamp;";
        List<Message> list = new ArrayList<>();
        try(PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, userIdA);
            ps.setInt(2, userIdB);
            ps.setInt(3, userIdB);
            ps.setInt(4, userIdA);
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    list.add(mapMessage(rs));
                }
            }
        }
        return list;
    }
    
    public void updateStatus(int messageId, MessageStatus status) throws SQLException {
        String sql = "UPDATE messages SET status = ? WHERE messageId = ?;";
        try(PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, status.name());
            ps.setInt(2, messageId);
            ps.executeUpdate();
        }
    }
    
    private Message mapMessage(ResultSet rs) throws SQLException {
         return new Message.Builder(rs.getInt("senderId"), rs.getInt("receiverId"), rs.getString("body"), MessageStatus.valueOf(rs.getString("status")), rs.getTimestamp("timestamp").toLocalDateTime())
                           .messageId(rs.getInt("messageId"))
                           .build();
    }
    
    public List<Message> getPendingMessages(int receiverId) throws SQLException {
        String sql = "SELECT * FROM messages WHERE reseciverId = ? AND status = ? ORDER BY timestamp";
        
        List<Message> list = new ArrayList<>();
        try(PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, receiverId);
            ps.setString(2, MessageStatus.PENDING.name());
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()){
                    list.add(mapMessage(rs));
                }
            }
        }
        return new ArrayList<>();
    }
}
