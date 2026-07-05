/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 *
 * @author Admin
 */
public class PasswordUtil {
    private PasswordUtil(){}
    
    public static String hash(String plainText) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(plainText.getBytes());
            
            StringBuilder hex = new StringBuilder(64);
            for(byte b: bytes) {
                hex.append(String.format("%x", b));
            }
            return hex.toString();
        } catch(NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm is not available.....");
        }
    }
    
    public static boolean matches(String plainText, String secureHash) {
        return hash(plainText).equals(secureHash);
    }
}
