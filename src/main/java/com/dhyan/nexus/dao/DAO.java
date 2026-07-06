/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.dao;

import com.dhyan.nexus.db.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author Admin
 */
public class DAO {
    protected Connection conn() throws SQLException {
        return DBConnection.getInstance().getConnection();
    }
}
