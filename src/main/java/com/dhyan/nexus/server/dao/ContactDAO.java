/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server.dao;

import com.dhyan.nexus.server.model.Contact;
import com.dhyan.nexus.common.enums.ContactStatus;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class ContactDAO extends DAO {
    public Contact sendRequest(int requesterId, int recipientId) throws SQLException {
        if(requestExists(requesterId, recipientId)) return null;
        String sql = "INSERT INTO contacts(requesterId, recipientId, status) VALUES (?, ?, ?);";
        
        try(PreparedStatement ps = conn().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, requesterId);
            ps.setInt(2, recipientId);
            ps.setString(3, ContactStatus.PENDING.name());
            
            ps.executeUpdate();
            
            try(ResultSet rs = ps.getGeneratedKeys()) {
                if(rs.next()) {
                    return new Contact.Builder(requesterId, recipientId, ContactStatus.PENDING)
                                      .contactId(rs.getInt(1))
                                      .build();
                }
            }
        }
        return null;
    }

    public boolean acceptRequest(int requesterId, int recipientId) throws SQLException {
        String sql = "UPDATE contacts SET status = ? WHERE requesterId = ? AND recipientId = ? AND status = ?;";
        try(PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, ContactStatus.ACCEPTED.name());
            ps.setInt(2, requesterId);
            ps.setInt(3, recipientId);
            ps.setString(4, ContactStatus.PENDING.name());
            return ps.executeUpdate() == 1;
        }
    }
    
    public boolean declineRequestByUser(int requesterId, int recipientId) throws SQLException {
        String sql = "DELETE FROM contacts where requesterId = ? AND recipientId = ? AND status = ?;";
        try(PreparedStatement ps = conn().prepareStatement(sql)){
            ps.setInt(1, requesterId);
            ps.setInt(2, recipientId);
            ps.setString(3, ContactStatus.PENDING.name());
            return ps.executeUpdate() == 1;
        }
    }

    public Contact findById(int contactId) throws SQLException {
        String sql = "SELECT * FROM contacts WHERE contactId = ?;";
        
        try(PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, contactId);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    return mapContact(rs);
                }
            }
        }
        return null;
    }

    public List<Contact> getPendingRequests(int userId) throws SQLException {
        String sql = "SELECT * FROM contacts WHERE recipientId = ? AND status = ?;";
        List<Contact> list = new ArrayList<>();
        try(PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, ContactStatus.PENDING.name());
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    list.add(mapContact(rs));
                }
            }
        }
        return list;
    }

    public List<Contact> getContacts(int userId) throws SQLException {
        String sql = "SELECT * FROM contacts WHERE (requesterId = ? OR recipientId = ?) AND status = ?;";
        List<Contact> list = new ArrayList<>();
        try(PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, userId);
            ps.setString(3, ContactStatus.ACCEPTED.name());
            
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    list.add(mapContact(rs));
                }
            }
        }
        return list;
    }

    public boolean removeContact(int contactId) throws SQLException {
        String sql = "DELETE FROM contacts WHERE contactId = ?;";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, contactId);
            if(ps.executeUpdate() == 1) return true;
        }
        return false;
    }
    
    public boolean isAlreadyAContact(int requesterId, int receiverId) throws SQLException{
        String sql = "SELECT COUNT(*) FROM contacts WHERE ((requesterId = ? AND recipientId = ?) OR (requesterId = ? AND recipientId = ?)) AND status = ?;";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, requesterId);
            ps.setInt(2, receiverId);
            ps.setInt(3, receiverId);
            ps.setInt(4, requesterId);
            ps.setString(5, ContactStatus.ACCEPTED.name());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
    
    private Contact mapContact(ResultSet rs) throws SQLException {
        return new Contact.Builder(rs.getInt("requesterId"), rs.getInt("recipientId"), ContactStatus.valueOf(rs.getString("status")))
                          .contactId(rs.getInt("contactId"))
                          .build();
    }
    
    private boolean requestExists(int requesterId, int recipientId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM contacts WHERE (requesterId = ? AND recipientId = ?) OR (requesterId = ? AND recipientId = ?);";
        
        try(PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, requesterId);
            ps.setInt(2, recipientId);
            ps.setInt(3, recipientId);
            ps.setInt(4, requesterId);
            
            try(ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }
}
