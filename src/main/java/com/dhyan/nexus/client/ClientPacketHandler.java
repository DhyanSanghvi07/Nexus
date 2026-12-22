/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dhyan.nexus.client;

import com.dhyan.nexus.client.model.ClientContact;
import com.dhyan.nexus.client.model.ContactRequest;
import com.dhyan.nexus.common.enums.PacketType;
import com.dhyan.nexus.common.packets.ErrorPacket;
import com.dhyan.nexus.common.packets.Packet;
import com.dhyan.nexus.common.packets.auth.LoginResponsePacket;
import com.dhyan.nexus.common.packets.auth.RegisterResponsePacket;
import com.dhyan.nexus.common.packets.contacts.AddContactAcceptPacket;
import com.dhyan.nexus.common.packets.contacts.AddContactRequestPacket;
import com.dhyan.nexus.common.packets.contacts.ContactAddedPacket;
import com.dhyan.nexus.common.packets.contacts.ContactRequestReceivedPacket;
import com.dhyan.nexus.common.packets.messages.MessagePacket;
import com.dhyan.nexus.common.packets.messages.MessageStatusPacket;
import com.dhyan.nexus.common.packets.messages.TypingPacket;
import com.dhyan.nexus.common.packets.user.UserInfoPacket;
import com.dhyan.nexus.common.packets.user.UserStatusPacket;
import com.dhyan.nexus.ui.MainFrame;

/**
 *
 * @author Admin
 */
public class ClientPacketHandler {
    
    private ClientPacketHandler() {}
    
    public static void handle(Packet packet, Client client) {
        switch(packet.getType()) {
            case PacketType.LOGIN_RESPONSE:
                handleLoginResponse((LoginResponsePacket) packet, client);
                break;
            case PacketType.REGISTER_RESPONSE:
                handleRegisterResponse((RegisterResponsePacket) packet, client);
                break;
            case PacketType.MESSAGE:
                handleMessage((MessagePacket) packet, client);
                break;
            case PacketType.MESSAGE_STATUS:
                handleMessageStatus((MessageStatusPacket) packet, client);
                break;    
            case PacketType.USER_INFO:
                handleUserInfo((UserInfoPacket) packet, client);
                break;    
            case PacketType.USER_STATUS:
                handleUserStatus((UserStatusPacket) packet, client);
                break;    
            case PacketType.ADD_CONTACT_REQUEST:
                handleAddContactRequest((AddContactRequestPacket) packet, client);
                break;    
            case PacketType.ADD_CONTACT_ACCEPT:
                handleAddContactAccept((AddContactAcceptPacket) packet, client);
                break;
            case PacketType.CONTACT_REQUEST_RECEIVED_PACKET:
                handleContactRequestReceivedPacket((ContactRequestReceivedPacket) packet, client);
                break;
            case PacketType.CONTACT_ADDED:
                handleContactAdded((ContactAddedPacket) packet, client);
                break;
            case PacketType.ERROR:
                handleError((ErrorPacket) packet, client);
                break;
            case PacketType.TYPING:
                handleTyping((TypingPacket) packet, client);
                break;
            default:
                System.out.println("Invalid Packet");
        }
    }
    
    private static void handleLoginResponse(LoginResponsePacket packet, Client client) {
        if(client != null)
            client.loginSuccessful(packet.getUserInfo());
    }
    private static void handleRegisterResponse(RegisterResponsePacket packet, Client client) {
        if(client != null)
            client.registerSuccessful(packet.getUserInfo());
    }
    private static void handleMessage(MessagePacket packet, Client client) {
        System.out.println("In client Packet handler on receiving end!");
        MainFrame mainFrame = client.getMainFrame();
        if(mainFrame != null){
            mainFrame.onMessageReceived(packet);
        }
    }
    private static void handleMessageStatus(MessageStatusPacket packet, Client client) {}
    private static void handleUserInfo(UserInfoPacket packet, Client client) {}
    private static void handleUserStatus(UserStatusPacket packet, Client client) {}
    private static void handleAddContactRequest(AddContactRequestPacket packet, Client client) {}
    private static void handleContactRequestReceivedPacket(ContactRequestReceivedPacket packet, Client client) {
        client.addPendingContactRequest(new ContactRequest(packet.getRequesterId(), packet.getRecipientId(), packet.getRequesterUsername(), packet.getRequesterProfilePic()));
    }
    private static void handleAddContactAccept(AddContactAcceptPacket packet, Client client) {}
    private static void handleContactAdded(ContactAddedPacket packet, Client client) {
        ClientContact contact = new ClientContact.Builder(packet.getUserId(), packet.getUsername()).bio(packet.getBio()).profilePic(packet.getProfilePic()).online(true).build();
        client.addContact(contact);
    }
    private static void handleError(ErrorPacket packet, Client client) {
        System.out.println("--------------------------------------------------");
        String packetMessage = packet.getMessage();
        System.out.println(packet.getCode() + ": " + packetMessage);
        switch(packet.getCode()) {
            case 405:
            case 401:
                client.displayLoginError(packetMessage);
                break;
            case 402:
            case 403:
                client.displayRegisterError(packetMessage);
                break;
            case 406:
            case 407:
            case 408:
            case 410:
                client.displayAddFriendError(packetMessage);
                break;
            case 409:
                System.out.println(packetMessage);
                break;
            case 500:
                System.out.println(packetMessage);
        }
    }
    private static void handleTyping(TypingPacket packet, Client client) {}
}
