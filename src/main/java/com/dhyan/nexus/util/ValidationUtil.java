/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.util;

/**
 *
 * @author Admin
 */
public class ValidationUtil {
    public static boolean isLongEnough(String username, int length) {
        return username.length() >= length;
    }
    
    public static boolean isEmailValid(String email) {
        return email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,}){0,1}");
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
