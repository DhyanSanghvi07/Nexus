/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.server;

import com.dhyan.nexus.common.enums.MessageStatus;
import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.packets.Packet;
import com.dhyan.nexus.common.packets.ErrorPacket;
import com.dhyan.nexus.common.packets.auth.LoginPacket;
import com.dhyan.nexus.common.packets.auth.LoginResponsePacket;
import com.dhyan.nexus.common.packets.auth.RegisterPacket;
import com.dhyan.nexus.common.packets.auth.RegisterResponsePacket;
import com.dhyan.nexus.common.packets.contacts.AddContactAcceptPacket;
import com.dhyan.nexus.common.packets.contacts.AddContactDeclinePacket;
import com.dhyan.nexus.common.packets.contacts.AddContactRequestPacket;
import com.dhyan.nexus.common.packets.contacts.ContactAddedPacket;
import com.dhyan.nexus.common.packets.contacts.ContactRequestReceivedPacket;
import com.dhyan.nexus.common.packets.messages.GetConversationPacket;
import com.dhyan.nexus.common.packets.messages.MessagePacket;
import com.dhyan.nexus.common.packets.messages.MessageStatusPacket;
import com.dhyan.nexus.common.packets.messages.TypingPacket;
import com.dhyan.nexus.common.packets.user.UserInfoPacket;
import com.dhyan.nexus.common.packets.user.UserStatusPacket;
import com.dhyan.nexus.server.dao.ContactDAO;
import com.dhyan.nexus.server.dao.MessageDAO;
import com.dhyan.nexus.server.dao.UserDAO;
import com.dhyan.nexus.server.model.User;
import com.dhyan.nexus.server.model.Contact;
import com.dhyan.nexus.server.model.Message;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author Admin
 */
public class ServerPacketHandler {
    private static final UserDAO userDAO = new UserDAO();
    private static final ContactDAO contactDAO = new ContactDAO();
    private static final MessageDAO messageDAO = new MessageDAO();
    public static void handle(Packet packet, ClientHandler clientHandler, ClientRegistry registry) {
        switch(packet.getType()) {
            case PacketType.LOGIN:
                handleLogin((LoginPacket) packet, clientHandler, registry);
                break;
            case PacketType.REGISTER:
                handleRegister((RegisterPacket) packet, clientHandler, registry);
                break;
            case PacketType.LOGOUT:
                handleLogout(clientHandler, registry);
                break;
            case PacketType.MESSAGE:
                handleMessage((MessagePacket) packet, clientHandler, registry);
                break;
            case PacketType.MESSAGE_STATUS:
                handleMessageStatus((MessageStatusPacket) packet, clientHandler, registry);
                break;    
            case PacketType.GET_CONVERSATION:
                handleGetConversation((GetConversationPacket) packet, clientHandler, registry);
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
            case PacketType.ADD_CONTACT_DECLINE:
                handleAddContactDecline((AddContactDeclinePacket) packet, clientHandler, registry);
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
            System.out.println("Login email=" + packet.getEmail() + " hash=" + packet.getPasswordHash());
            if(!userDAO.emailExists(packet.getEmail())){
                clientHandler.send(new ErrorPacket(405, "Email not registered, First register!", 0, LocalDateTime.now()));
                return;
            }
            User user = userDAO.login(packet.getEmail(), packet.getPasswordHash());
            if(user != null) {
                String userName = user.getUserName();
                if (registry.isOnline(userName)) {
                    clientHandler.send(new ErrorPacket(401, "You are already logged in on another device", 0, LocalDateTime.now()));
                    return;
                }
                UserInfoPacket userInfo = new UserInfoPacket(user.getId(), user.getEmail(), userName, user.getBio(), user.getProfilePic(), 0, LocalDateTime.now());
                clientHandler.setUserName(userName);
                registry.add(userName, clientHandler);
                clientHandler.send(new LoginResponsePacket(0, LocalDateTime.now(), userInfo));
                
                List<Contact> contacts = contactDAO.getContacts(user.getId());
                for (Contact contact : contacts) {
                    int otherId = (contact.getRequesterId() == user.getId()) ? contact.getRecipientId() : contact.getRequesterId();
                    User other = userDAO.findById(otherId);
                    if (other != null)
                        clientHandler.send(new ContactAddedPacket(other.getId(), other.getUserName(), other.getBio(), other.getProfilePic(), 0, LocalDateTime.now()));
                }
                
                List<Contact> pendingRequests = contactDAO.getPendingRequests(user.getId());
                for (Contact c : pendingRequests) {
                    User requester = userDAO.findById(c.getRequesterId());
                    if (requester != null)
                        clientHandler.send(new ContactRequestReceivedPacket(requester.getId(), user.getId(), requester.getUserName(), requester.getProfilePic(), 0, LocalDateTime.now()));
                }
            } else {
                clientHandler.send(new ErrorPacket(401, "Invalid Credentials", 0, LocalDateTime.now()));
                System.out.println("Failed!!");
            }
        } catch (SQLException e) {
            clientHandler.send(new ErrorPacket(500, e.getMessage(), 0, LocalDateTime.now()));
        }
    }
    private static void handleRegister(RegisterPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        try {
            if(userDAO.usernameExists(packet.getUsername())) {
                clientHandler.send(new ErrorPacket(403, "Username Already taken!", 0, LocalDateTime.now()));
                return;
            }
            
            if(userDAO.emailExists(packet.getEmail())) {
                clientHandler.send(new ErrorPacket(403, "Email is already registered, please login!", 0, LocalDateTime.now()));
                return;
            }
            User user = userDAO.register(packet.getUsername(), packet.getEmail(), packet.getPasswordHash());
            if(user != null) {
                System.out.println(user);
                String userName = user.getUserName();
                UserInfoPacket userInfo = new UserInfoPacket(user.getId(), user.getEmail(), userName, user.getBio(), user.getProfilePic(), 0, LocalDateTime.now());
                clientHandler.setUserName(userName);
                registry.add(userName, clientHandler);
                clientHandler.send(new RegisterResponsePacket(0, LocalDateTime.now(), userInfo));
            } else {
                clientHandler.send(new ErrorPacket(402, "Unable to Register at the moment!", 0, LocalDateTime.now()));
            }
        } catch (SQLException e) {
            clientHandler.send(new ErrorPacket(500, e.getMessage(), 0, LocalDateTime.now()));
        }
    }
    public static void handleLogout(ClientHandler clientHandler, ClientRegistry registry) {
        try{
            String userName = clientHandler.getUserName();
            if(userName != null){
                User user = userDAO.findByUsername(userName);
                if(user != null)
                    userDAO.updateLastSeen(user.getId(), LocalDateTime.now());
                registry.remove(userName);
                clientHandler.setUserName(null);
                System.out.println(userName + " Logged out!");
            }
        } catch(SQLException e){
            System.out.println("Some Error occured in Logging out!");
        }
    }
    private static void handleMessage(MessagePacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        try {
            System.out.println("In server packet handler");
            String senderUsername = clientHandler.getUserName();
            String receiverUsername = packet.getReceiverUsername();
            if(!userDAO.usernameExists(senderUsername) || !userDAO.usernameExists(receiverUsername)) {
                clientHandler.send(new ErrorPacket(409, "Some error in the username in the message packet!", 0, LocalDateTime.now()));
                return;
            }
            User sender = userDAO.findByUsername(senderUsername);
            User receiver = userDAO.findByUsername(packet.getReceiverUsername());
            Message savedMessage = messageDAO.sendMessage(sender.getId(), receiver.getId(), packet.getBody(), MessageStatus.PENDING);
            if (savedMessage == null) {
                throw new SQLException("Message could not be saved.");
            }
            ClientHandler receipentClient = registry.get(receiverUsername);
            if(receipentClient != null) {
                receipentClient.send(new MessagePacket(savedMessage.getMessageId(), senderUsername, receiverUsername, savedMessage.getBody(), 0, savedMessage.getTimestamp()));
            }
            System.out.println("Forwarding to: " + receiverUsername + " | online: " + (receipentClient != null));
        } catch(SQLException e){
            clientHandler.send(new ErrorPacket(500, e.getMessage(), 0, LocalDateTime.now()));
        }
    }
    private static void handleMessageStatus(MessageStatusPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received MessageStatusPacket packet");
    }
    private static void handleGetConversation(GetConversationPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        try {
            User me = userDAO.findByUsername(clientHandler.getUserName());
            User other = userDAO.findByUsername(packet.getOtherUsername());
            if(me == null || other == null)
                return;
            List<Message> conversation = messageDAO.getConversation(me.getId(), other.getId());
            for(Message msg : conversation){
                String sender = (msg.getSenderId() == me.getId()) ? me.getUserName() : other.getUserName();
                String receiver = (msg.getReceiverId()== me.getId()) ? me.getUserName() : other.getUserName();
                clientHandler.send(new MessagePacket(msg.getMessageId(), sender, receiver, msg.getBody(), 0, msg.getTimestamp()));
            }
        } catch(SQLException e){
            clientHandler.send(new ErrorPacket(500, e.getMessage(), 0, LocalDateTime.now()));
        }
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
                clientHandler.send(new ErrorPacket(406, "No Such User", 0, LocalDateTime.now()));
                return;
            }
            if (senderUser == null) {
                clientHandler.send(new ErrorPacket(420, "Unable to identify sender", 0, LocalDateTime.now()));
                return;
            }
            if (contactDAO.isAlreadyAContact(senderUser.getId(), receiverUser.getId())) {
                clientHandler.send(new ErrorPacket(410, "They are already a friend!", 0, LocalDateTime.now()));
                return;
            }
            Contact contact = contactDAO.sendRequest(senderUser.getId(), receiverUser.getId());
            if(contact == null) {
                clientHandler.send(new ErrorPacket(407, "Contact request already exists", 0, LocalDateTime.now()));
                return;
            }
            
            ClientHandler receipentClient = registry.get(receiverUser.getUserName());
            if(receipentClient != null) {
                receipentClient.send(new ContactRequestReceivedPacket(senderUser.getId(), receiverUser.getId(), senderUser.getUserName(), senderUser.getProfilePic(), 0, LocalDateTime.now()));
            }
        } catch(SQLException e){
            clientHandler.send(new ErrorPacket(408, "Unable to send contact request currently!", 0, LocalDateTime.now()));
        }
    }
    private static void handleAddContactAccept(AddContactAcceptPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        try {
            User recipient = userDAO.findByUsername(clientHandler.getUserName());
            User requester = userDAO.findById(packet.getUserId());
            if(recipient == null || requester == null) {
                clientHandler.send(new ErrorPacket(406, "User not found", 0, LocalDateTime.now()));
                return;
            }
            boolean accepted = contactDAO.acceptRequest(requester.getId(), recipient.getId());
            if (!accepted) {
                clientHandler.send(new ErrorPacket(408, "No pending contact request found", 0, LocalDateTime.now()));
                return;
            }
            clientHandler.send(new ContactAddedPacket(requester.getId(), requester.getUserName(), requester.getBio(), requester.getProfilePic(), 0, LocalDateTime.now()));
            ClientHandler requesterClientHandler = registry.get(requester.getUserName());
            if(requesterClientHandler != null)
                requesterClientHandler.send(new ContactAddedPacket(recipient.getId(), recipient.getUserName(), recipient.getBio(), recipient.getProfilePic(), 0, LocalDateTime.now()));
        } catch(SQLException e) {
          clientHandler.send(new ErrorPacket(500, e.getMessage(), 0, LocalDateTime.now()));
        }
    }
    private static void handleAddContactDecline(AddContactDeclinePacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        try {
            User recipient = userDAO.findByUsername(clientHandler.getUserName());
            if(recipient != null){
                contactDAO.declineRequestByUser(packet.getUserId(), recipient.getId());
            }
        } catch(SQLException e){
            clientHandler.send(new ErrorPacket(500, e.getMessage(), 0, LocalDateTime.now()));
        }
    }
    private static void handleError(ErrorPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received ErrorPacket packet");
    }
    private static void handleTyping(TypingPacket packet, ClientHandler clientHandler, ClientRegistry registry) {
        System.out.println("Received TypingPacket packet");
    }
}
