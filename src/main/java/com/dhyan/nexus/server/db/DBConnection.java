/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Admin
 */
public class DBConnection {
    private static DBConnection instance = null;
    private Connection connection = null;
    private static final String CONNECTION_URL = "jdbc:mysql://localhost:3306/nexus";
    private static final String userName = "root";
    private static final String password = "Unnati@123";
    
    private DBConnection() throws SQLException {
        connection = DriverManager.getConnection(CONNECTION_URL, userName, password);
    }
    
    public static DBConnection getInstance() throws SQLException {
        if(instance == null){
            synchronized (DBConnection.class) {
                if(instance == null) {
                    instance = new DBConnection();
                }
            }
        }
        return instance;
    }
    
    public Connection getConnection() throws SQLException {
        if(connection == null | connection.isClosed()) {
            connection = DriverManager.getConnection(CONNECTION_URL, userName, password);
        }
        return connection;
    }
    
    public void close() throws SQLException {
        if(connection != null || !connection.isClosed()) {
            connection.close();
        }
    }
}