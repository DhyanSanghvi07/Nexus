/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server;

import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.packets.Packet;
import com.dhyan.nexus.common.packets.ErrorPacket;
import com.dhyan.nexus.common.packets.auth.LoginPacket;
import com.dhyan.nexus.common.packets.auth.LoginResponsePacket;
import com.dhyan.nexus.common.packets.auth.RegisterPacket;
import com.dhyan.nexus.common.packets.auth.RegisterResponsePacket;
import com.dhyan.nexus.common.packets.contacts.AddContactAcceptPacket;
import com.dhyan.nexus.common.packets.contacts.AddContactRequestPacket;
import com.dhyan.nexus.common.packets.contacts.ContactRequestReceivedPacket;
import com.dhyan.nexus.common.packets.messages.MessagePacket;
import com.dhyan.nexus.common.packets.messages.MessageStatusPacket;
import com.dhyan.nexus.common.packets.messages.TypingPacket;
import com.dhyan.nexus.common.packets.user.UserInfoPacket;
import com.dhyan.nexus.common.packets.user.UserStatusPacket;
import com.dhyan.nexus.server.dao.ContactDAO;
import com.dhyan.nexus.server.dao.UserDAO;
import com.dhyan.nexus.server.model.User;
import com.dhyan.nexus.server.model.Contact;
import java.sql.SQLException;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class ServerPacketHandler {
    private static final UserDAO userDAO = new UserDAO();
    private static final ContactDAO contactDAO = new ContactDAO();
    private static final LocalDateTime now = LocalDateTime.now();
    public static void handle(Packet packet, ClientHandler clientHandler, ClientRegistry registry) {
        switch(packet.getType()) {
            case PacketType.LOGIN:
                handleLogin((LoginPacket) packet, clientHandler, registry);
                break;
            case PacketType.REGISTER:
                handleRegister((RegisterPacket) packet, clientHandler, registry);
                break;
            case PacketType.MESSAGE:
                handleMessage((MessagePacket) packet, clientHandler, registry);
                break;
            case PacketType.MESSAGE_STATUS:
                handleMessageStatus((MessageStatusPacket) packet, clientHandler, registry);
                break;    
            case PacketType.USER_INFO:
                handleUserInfo((UserInfoPacket) packet, clientHandler, registry);
                break;    
            case PacketType.USER_STATUS:
                handleUserStatus((UserStatusPacket) packet, clientHandler, registry);
                break;    
            case PacketType.ADD_CONTACT_REQUEST:
                handleAddContactRequest((AddContactRequestPacket) packet, clientHandler, registry);
                break;    
            case PacketType.ADD_CONTACT_ACCEPT:
                handleAddContactAccept((AddContactAcceptPacket) packet, clientHandler, registry);
                break;
            case PacketType.ERROR:
                handleError((ErrorPacket) packet, clientHandler, registry);
                break;
            case PacketType.TYPING:
                handleTyping((TypingPacket) packet, clientHandler, registry);
                break;
        }
    }
        
    private static void handleLogin(LoginPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        try {
            if(!userDAO.emailExists(packet.getEmail())){
                clientHandler.send(new ErrorPacket(405, "Email not registered, First register!", 0, now));
                return;
            }
            User user = userDAO.login(packet.getEmail(), packet.getPasswordHash());
            if(user != null) {
                String userName = user.getUserName();
                if (registry.isOnline(userName)) {
                    clientHandler.send(new ErrorPacket(401, "You are already logged in on another device", 0, now));
                    return;
                }
                UserInfoPacket userInfo = new UserInfoPacket(user.getId(), user.getEmail(), userName, user.getBio(), user.getProfilePic(), 0, now);
                clientHandler.setUserName(userName);
                registry.add(userName, clientHandler);
                clientHandler.send(new LoginResponsePacket(0, now, userInfo));
            } else {
                clientHandler.send(new ErrorPacket(401, "Invalid Credentials", 0, now));
                System.out.println("Failed!!");
            }
        } catch (SQLException e) {
            clientHandler.send(new ErrorPacket(500, e.getMessage(), 0, now));
        }
    }
    private static void handleRegister(RegisterPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        try {
            System.out.println("Here......1");
            if(userDAO.usernameExists(packet.getUsername())) {
                clientHandler.send(new ErrorPacket(403, "Username Already taken!", 0, now));
                return;
            }
            
            if(userDAO.emailExists(packet.getEmail())) {
                clientHandler.send(new ErrorPacket(403, "Email is already registered, please login!", 0, now));
                return;
            }
            User user = userDAO.register(packet.getUsername(), packet.getEmail(), packet.getPasswordHash());
            if(user != null) {
                System.out.println(user);
                String userName = user.getUserName();
                UserInfoPacket userInfo = new UserInfoPacket(user.getId(), user.getEmail(), userName, user.getBio(), user.getProfilePic(), 0, now);
                clientHandler.setUserName(userName);
                registry.add(userName, clientHandler);
                clientHandler.send(new RegisterResponsePacket(0, now, userInfo));
            } else {
                clientHandler.send(new ErrorPacket(402, "Unable to Register at the moment!", 0, now));
            }
        } catch (SQLException e) {
            clientHandler.send(new ErrorPacket(500, e.getMessage(), 0, LocalDateTime.now()));
        }
    }
    private static void handleMessage(MessagePacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received MessagePacket packet");
    }
    private static void handleMessageStatus(MessageStatusPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received MessageStatusPacket packet");
    }
    private static void handleUserInfo(UserInfoPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received UserInfoPacket packet");
    }
    private static void handleUserStatus(UserStatusPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received UserStatusPacket packet");
    }
    private static void handleAddContactRequest(AddContactRequestPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        try{
            User receiverUser = userDAO.findByUsername(packet.getUsername());
            User senderUser = userDAO.findByUsername(clientHandler.getUserName());
            if(receiverUser == null){
                clientHandler.send(new ErrorPacket(406, "No Such User", 0, now));
                return;
            }
            if (senderUser == null) {
                clientHandler.send(new ErrorPacket(420, "Unable to identify sender", 0, now));
                return;
            }
            Contact contact = contactDAO.sendRequest(senderUser.getId(), receiverUser.getId());
            if(contact == null) {
                clientHandler.send(new ErrorPacket(407, "Contact request already exists", 0, now));
                return;
            }
            
            ClientHandler receipentClient = registry.get(receiverUser.getUserName());
            if(receipentClient != null) {
                receipentClient.send(new ContactRequestReceivedPacket(senderUser.getId(), receiverUser.getId(), senderUser.getUserName(), senderUser.getProfilePic(), 0, now));
            }
        } catch(SQLException e){
            clientHandler.send(new ErrorPacket(408, "Unable to send contact request currently!", 0, now));
        }
    }
    private static void handleAddContactAccept(AddContactAcceptPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received AddContactAcceptPacket packet");
    }
    private static void handleError(ErrorPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received ErrorPacket packet");
    }
    private static void handleTyping(TypingPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received TypingPacket packet");
    }
}
