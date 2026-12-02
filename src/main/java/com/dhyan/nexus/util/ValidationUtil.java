/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.util;

import com.dhyan.nexus.server.dao.UserDAO;
import java.sql.SQLException;
/**
 *
 * @author Admin
 */
public class ValidationUtil {
    private static UserDAO userDAO = new UserDAO();
    private ValidationUtil(){}
    
    public static boolean isUsernameAvailable(String username) {
        try {
            return !userDAO.usernameExists(username);
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean isLongEnough(String username, int length) {
        return username.length() >= length;
    }
    
    public static boolean isEmailValid(String email) {
        return email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,}){0,1}");
    }
    
    public static boolean isEmailAvailable(String email) {
        try {
            return !userDAO.emailExists(email);
        } catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean hasUppercase(String text) {
        return text.matches(".*[A-Z].*");
    }
    
    public static boolean hasLowercase(String text) {
        return text.matches(".*[a-z].*");
    }
    
    public static boolean hasDigit(String text) {
        return text.matches(".*\\d.*");
    }
    
    public static boolean hasSpecialCharacter(String text) {
        return text.matches(".*[^a-zA-Z0-9].*");
    }
}
