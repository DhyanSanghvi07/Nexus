/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.dhyan.nexus;

import com.dhyan.nexus.client.Client;
import com.dhyan.nexus.ui.Login;

/**
 *
 * @author Admin
 */
public class Nexus {
    private static final Client client = new Client();
    public static void main(String[] args) {
        client.connect();
        
        Login login = new Login(client);
        login.setVisible(true);
        client.setLoginFrame(login);
        
        
    }
}
