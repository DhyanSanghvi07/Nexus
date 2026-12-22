/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.dhyan.nexus.ui;

import com.dhyan.nexus.client.Client;
import com.dhyan.nexus.client.model.ClientContact;
import com.dhyan.nexus.client.model.ContactRequest;
import com.dhyan.nexus.common.packets.auth.LogoutPacket;
import com.dhyan.nexus.common.packets.messages.GetConversationPacket;
import com.dhyan.nexus.common.packets.messages.MessagePacket;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.KeyEvent;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

/**
 *
 * @author Admin
 */


public class MainFrame extends javax.swing.JFrame {
    private static final Color PRIMARY = new Color(0, 200, 83);
    private int mouseX, mouseY;
    private final Client client;
    private final ContactsNavigationPanel contactsNavigationPanel;
    private ClientContact selectedContact = null;
    private final Map<String, List<MessagePacket>> chatHistory = new HashMap<>();
    private final Set<String> loadedConversations = new HashSet<>();
    /**
     * Creates new form MainFrame
     * @param client
     */
    public MainFrame(Client client) {
        this.client = client;
        initComponents();
        setLocationRelativeTo(null);
        contactsNavigationPanel = new ContactsNavigationPanel(client);
        initializeChatScrollPane();
    }
    
    public void showAddFriendErrorMessage(String message){
        contactsNavigationPanel.showErrorMessage(message);
    }
    
    public void reRenderPendingContacts(){
        ScrollPanePanel.revalidate();
        ScrollPanePanel.repaint();
    }
    
    public void addPendingContactRequest(ContactRequest request) {
        contactsNavigationPanel.addPendingRequests(this.client.getPendingRequests());
    }
    
    private void addOtherMessage(String body) {
        OtherMessage message = new OtherMessage(body);
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 5));
        wrapper.setOpaque(false);
        wrapper.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        wrapper.add(message, BorderLayout.WEST);
        int height = wrapper.getPreferredSize().height;
        wrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
        ChatPanel.add(wrapper);
        ChatPanel.revalidate();
        ChatPanel.repaint();
        ChatScrollPane.validate();
        ChatScrollPane.getVerticalScrollBar().setValue(ChatScrollPane.getVerticalScrollBar().getMaximum());
    }
    
    private void addMyMessage(String body) {
        MyMessage message = new MyMessage(body);
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        wrapper.add(message, BorderLayout.EAST);
        int height = wrapper.getPreferredSize().height;
        wrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
        ChatPanel.add(wrapper);
        ChatPanel.revalidate();
        ChatPanel.repaint();
        ChatScrollPane.validate();
        ChatScrollPane.getVerticalScrollBar().setValue(ChatScrollPane.getVerticalScrollBar().getMaximum());
    }
    
    public void openConversation(ClientContact contact) {
        selectedContact = contact;
        String otherUser = selectedContact.getUsername();
        if(loadedConversations.add(otherUser)){
            chatHistory.put(otherUser, new ArrayList<>());
            client.sendPacket(new GetConversationPacket(otherUser, 0, LocalDateTime.now()));
        }
        ChatPanel.removeAll();
        List<MessagePacket> messages = chatHistory.getOrDefault(contact.getUsername(), new ArrayList<>());
        for(MessagePacket message : messages){
            if(message.getSenderUsername().equals(client.getUsername())){
                addMyMessage(message.getBody());
            } else {
                addOtherMessage(message.getBody());
            }
        }
        ChatPanel.revalidate();
        ChatPanel.repaint();
    }
    
    private void sendCurrentMessage() {
        String body = MessageTxt.getText().trim();
        if (selectedContact == null || body.isBlank()) {
            return;
        }
        MessagePacket message = new MessagePacket(0, this.client.getUsername(), this.selectedContact.getUsername(), body, 0, LocalDateTime.now());
        client.sendPacket(message);
        System.out.println("Sent message to server from sender client");
        chatHistory.computeIfAbsent(selectedContact.getUsername(), key -> new ArrayList<>()).add(message);
        addMyMessage(body);
        MessageTxt.setText("");
    }
    
    private void addCards(List<ClientContact> contacts) {
        for(ClientContact contact: contacts){
            ContactPanel panel = new ContactPanel(this, contact);
            ScrollPanePanel.add(panel);
        }
        ScrollPanePanel.revalidate();
        ScrollPanePanel.repaint();
    }
    
    public void reRenderChatPanels() {
        ChatIconSep.setForeground(PRIMARY);
        SettingsIconSep.setForeground(Color.BLACK);
        ContactsSep.setForeground(Color.BLACK);
        initializeChatScrollPane();
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSeparator1 = new javax.swing.JSeparator();
        Background = new javax.swing.JPanel();
        HorizontalSep = new javax.swing.JSeparator();
        Header = new javax.swing.JPanel();
        Logo = new javax.swing.JLabel();
        lblHeader = new javax.swing.JLabel();
        BtnClose = new javax.swing.JLabel();
        MainContent = new javax.swing.JPanel();
        NavigationPanel = new javax.swing.JPanel();
        SettingsIcon = new javax.swing.JLabel();
        ChatsIcon = new javax.swing.JLabel();
        ChatIconSep = new javax.swing.JSeparator();
        SettingsIconSep = new javax.swing.JSeparator();
        ContactsIcon = new javax.swing.JLabel();
        ContactsSep = new javax.swing.JSeparator();
        VerticalSep = new javax.swing.JSeparator();
        ChatsWindowScrollPane = new javax.swing.JScrollPane();
        ScrollPanePanel = new javax.swing.JPanel();
        RightPanel = new javax.swing.JPanel();
        MessagePanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        MessageTxt = new javax.swing.JTextArea();
        ChatScrollPane = new javax.swing.JScrollPane();
        ChatPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(0, 0, 0));
        setUndecorated(true);

        Background.setBackground(new java.awt.Color(0, 0, 0));
        Background.setForeground(new java.awt.Color(255, 255, 255));

        HorizontalSep.setBackground(new java.awt.Color(204, 204, 204));
        HorizontalSep.setPreferredSize(new java.awt.Dimension(1100, 3));

        Header.setBackground(new java.awt.Color(17, 17, 17));

        Logo.setBackground(new java.awt.Color(0, 0, 0));
        Logo.setIcon(new javax.swing.ImageIcon("D:\\Documents\\StudyLink\\Advanced Java\\Nexus\\src\\main\\java\\com\\dhyan\\nexus\\resources\\logo.png")); // NOI18N
        Logo.setOpaque(true);

        lblHeader.setBackground(new java.awt.Color(0, 0, 0));
        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("Nexus...");
        lblHeader.setOpaque(true);
        lblHeader.setPreferredSize(new java.awt.Dimension(1020, 40));
        lblHeader.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                lblHeaderMouseDragged(evt);
            }
        });
        lblHeader.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lblHeaderMousePressed(evt);
            }
        });

        BtnClose.setBackground(new java.awt.Color(0, 0, 0));
        BtnClose.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        BtnClose.setForeground(new java.awt.Color(255, 255, 255));
        BtnClose.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BtnClose.setText("X");
        BtnClose.setOpaque(true);
        BtnClose.setPreferredSize(new java.awt.Dimension(40, 40));
        BtnClose.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnCloseMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnCloseMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnCloseMouseExited(evt);
            }
        });

        javax.swing.GroupLayout HeaderLayout = new javax.swing.GroupLayout(Header);
        Header.setLayout(HeaderLayout);
        HeaderLayout.setHorizontalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HeaderLayout.createSequentialGroup()
                .addComponent(Logo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 1014, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(BtnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );
        HeaderLayout.setVerticalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Logo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(BtnClose, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        MainContent.setBackground(new java.awt.Color(0, 0, 0));
        MainContent.setForeground(new java.awt.Color(255, 255, 255));

        NavigationPanel.setBackground(new java.awt.Color(0, 0, 0));
        NavigationPanel.setPreferredSize(new java.awt.Dimension(45, 654));

        SettingsIcon.setBackground(new java.awt.Color(0, 0, 0));
        SettingsIcon.setForeground(new java.awt.Color(255, 255, 255));
        SettingsIcon.setIcon(new javax.swing.ImageIcon("D:\\Documents\\StudyLink\\Advanced Java\\Nexus\\src\\main\\java\\com\\dhyan\\nexus\\resources\\gear.png")); // NOI18N
        SettingsIcon.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        SettingsIcon.setOpaque(true);
        SettingsIcon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SettingsIconMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                SettingsIconMouseEntered(evt);
            }
        });

        ChatsIcon.setBackground(new java.awt.Color(0, 0, 0));
        ChatsIcon.setForeground(new java.awt.Color(255, 255, 255));
        ChatsIcon.setIcon(new javax.swing.ImageIcon("D:\\Documents\\StudyLink\\Advanced Java\\Nexus\\src\\main\\java\\com\\dhyan\\nexus\\resources\\chat symbol.png")); // NOI18N
        ChatsIcon.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ChatsIcon.setOpaque(true);
        ChatsIcon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ChatsIconMouseClicked(evt);
            }
        });

        ChatIconSep.setBackground(new java.awt.Color(0, 0, 0));
        ChatIconSep.setForeground(new java.awt.Color(0, 200, 83));
        ChatIconSep.setPreferredSize(new java.awt.Dimension(35, 3));

        SettingsIconSep.setBackground(new java.awt.Color(0, 0, 0));
        SettingsIconSep.setForeground(new java.awt.Color(0, 0, 0));

        ContactsIcon.setBackground(new java.awt.Color(0, 0, 0));
        ContactsIcon.setForeground(new java.awt.Color(0, 0, 0));
        ContactsIcon.setIcon(new javax.swing.ImageIcon("D:\\Documents\\StudyLink\\Advanced Java\\Nexus\\src\\main\\java\\com\\dhyan\\nexus\\resources\\Contacts.png")); // NOI18N
        ContactsIcon.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ContactsIcon.setOpaque(true);
        ContactsIcon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ContactsIconMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ContactsIconMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ContactsIconMouseExited(evt);
            }
        });

        ContactsSep.setBackground(new java.awt.Color(0, 0, 0));
        ContactsSep.setForeground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout NavigationPanelLayout = new javax.swing.GroupLayout(NavigationPanel);
        NavigationPanel.setLayout(NavigationPanelLayout);
        NavigationPanelLayout.setHorizontalGroup(
            NavigationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ChatIconSep, javax.swing.GroupLayout.DEFAULT_SIZE, 45, Short.MAX_VALUE)
            .addComponent(SettingsIconSep)
            .addComponent(ContactsSep, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(NavigationPanelLayout.createSequentialGroup()
                .addGap(3, 3, 3)
                .addGroup(NavigationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ChatsIcon)
                    .addComponent(SettingsIcon)))
            .addGroup(NavigationPanelLayout.createSequentialGroup()
                .addGap(2, 2, 2)
                .addComponent(ContactsIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        NavigationPanelLayout.setVerticalGroup(
            NavigationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(NavigationPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ChatsIcon)
                .addGap(2, 2, 2)
                .addComponent(ChatIconSep, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(SettingsIcon)
                .addGap(2, 2, 2)
                .addComponent(SettingsIconSep, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ContactsIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(ContactsSep, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(504, Short.MAX_VALUE))
        );

        VerticalSep.setBackground(new java.awt.Color(255, 255, 255));
        VerticalSep.setOrientation(javax.swing.SwingConstants.VERTICAL);
        VerticalSep.setPreferredSize(new java.awt.Dimension(3, 657));

        ChatsWindowScrollPane.setBackground(new java.awt.Color(0, 0, 0));
        ChatsWindowScrollPane.setForeground(new java.awt.Color(0, 0, 0));
        ChatsWindowScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        ChatsWindowScrollPane.setPreferredSize(new java.awt.Dimension(380, 657));

        ScrollPanePanel.setBackground(new java.awt.Color(0, 0, 0));
        ScrollPanePanel.setForeground(new java.awt.Color(255, 255, 255));
        ScrollPanePanel.setLayout(new javax.swing.BoxLayout(ScrollPanePanel, javax.swing.BoxLayout.Y_AXIS));
        ChatsWindowScrollPane.setViewportView(ScrollPanePanel);

        RightPanel.setBackground(new java.awt.Color(20, 20, 20));

        jLabel1.setBackground(new java.awt.Color(0, 200, 83));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon("D:\\Documents\\StudyLink\\Advanced Java\\Nexus\\src\\main\\java\\com\\dhyan\\nexus\\resources\\send.png")); // NOI18N
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel1.setMaximumSize(new java.awt.Dimension(30, 30));
        jLabel1.setOpaque(true);
        jLabel1.setPreferredSize(new java.awt.Dimension(30, 30));
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });

        jScrollPane1.setBackground(new java.awt.Color(50, 50, 50));
        jScrollPane1.setForeground(new java.awt.Color(255, 255, 255));

        MessageTxt.setColumns(20);
        MessageTxt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        MessageTxt.setLineWrap(true);
        MessageTxt.setRows(1);
        MessageTxt.setTabSize(4);
        MessageTxt.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 0, 0, 0));
        MessageTxt.setCaretColor(new java.awt.Color(0, 200, 83));
        MessageTxt.setMaximumSize(new java.awt.Dimension(232, 40));
        MessageTxt.setSelectionColor(new java.awt.Color(0, 200, 83));
        MessageTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                MessageTxtKeyPressed(evt);
            }
        });
        jScrollPane1.setViewportView(MessageTxt);

        javax.swing.GroupLayout MessagePanelLayout = new javax.swing.GroupLayout(MessagePanel);
        MessagePanel.setLayout(MessagePanelLayout);
        MessagePanelLayout.setHorizontalGroup(
            MessagePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, MessagePanelLayout.createSequentialGroup()
                .addComponent(jScrollPane1)
                .addGap(1, 1, 1)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );
        MessagePanelLayout.setVerticalGroup(
            MessagePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, MessagePanelLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(MessagePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        ChatScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        ChatScrollPane.setPreferredSize(new java.awt.Dimension(672, 627));

        ChatPanel.setBackground(new java.awt.Color(21, 21, 21));
        ChatPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        ChatPanel.setLayout(new javax.swing.BoxLayout(ChatPanel, javax.swing.BoxLayout.Y_AXIS));
        ChatScrollPane.setViewportView(ChatPanel);

        javax.swing.GroupLayout RightPanelLayout = new javax.swing.GroupLayout(RightPanel);
        RightPanel.setLayout(RightPanelLayout);
        RightPanelLayout.setHorizontalGroup(
            RightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MessagePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(ChatScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        RightPanelLayout.setVerticalGroup(
            RightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, RightPanelLayout.createSequentialGroup()
                .addComponent(ChatScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(MessagePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout MainContentLayout = new javax.swing.GroupLayout(MainContent);
        MainContent.setLayout(MainContentLayout);
        MainContentLayout.setHorizontalGroup(
            MainContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MainContentLayout.createSequentialGroup()
                .addComponent(NavigationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(VerticalSep, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(ChatsWindowScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(RightPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        MainContentLayout.setVerticalGroup(
            MainContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(VerticalSep, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
            .addComponent(RightPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(MainContentLayout.createSequentialGroup()
                .addGroup(MainContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(NavigationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ChatsWindowScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout BackgroundLayout = new javax.swing.GroupLayout(Background);
        Background.setLayout(BackgroundLayout);
        BackgroundLayout.setHorizontalGroup(
            BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(HorizontalSep, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(MainContent, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        BackgroundLayout.setVerticalGroup(
            BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BackgroundLayout.createSequentialGroup()
                .addComponent(Header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(HorizontalSep, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(MainContent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    private void initializeChatScrollPane(){
        ScrollPanePanel.removeAll();
        addCards(this.client.getContacts());
    }
    
    private void initializeSettingsPane(){
        ScrollPanePanel.removeAll();
        // Add elements later
        ScrollPanePanel.revalidate();
        ScrollPanePanel.repaint();
    }
    
    private void initializeContactsPane(){
        ScrollPanePanel.removeAll();
        contactsNavigationPanel.addPendingRequests(this.client.getPendingRequests());
        ScrollPanePanel.add(contactsNavigationPanel);
        ScrollPanePanel.revalidate();
        ScrollPanePanel.repaint();
    }
    
    public void onMessageReceived(MessagePacket packet){
        boolean isMine = packet.getSenderUsername().equals(client.getUsername());
        String otherUser = isMine ? packet.getReceiverUsername() : packet.getSenderUsername();
        
        chatHistory.computeIfAbsent(otherUser, key -> new ArrayList<>()).add(packet);
        
        if(selectedContact != null && selectedContact.getUsername().equals(otherUser)){
            if (isMine) {
                addMyMessage(packet.getBody());
            } else {
                addOtherMessage(packet.getBody());
            }
        }
    }
    
    private void lblHeaderMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblHeaderMouseDragged
        setLocation(evt.getXOnScreen() - mouseX, evt.getYOnScreen() - mouseY);
    }//GEN-LAST:event_lblHeaderMouseDragged

    private void lblHeaderMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblHeaderMousePressed
        mouseX = evt.getX();
        mouseY = evt.getY();
    }//GEN-LAST:event_lblHeaderMousePressed

    private void BtnCloseMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCloseMouseClicked
        if(client.isConnected()){
            client.sendPacket(new LogoutPacket(0, LocalDateTime.now()));
            client.disconnect();
        }
        System.exit(0);
    }//GEN-LAST:event_BtnCloseMouseClicked

    private void BtnCloseMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCloseMouseEntered
        BtnClose.setBackground(Color.red);
    }//GEN-LAST:event_BtnCloseMouseEntered

    private void BtnCloseMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCloseMouseExited
        BtnClose.setBackground(Color.black);
    }//GEN-LAST:event_BtnCloseMouseExited

    private void SettingsIconMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SettingsIconMouseEntered
        setBackground(new Color(250, 250, 250));
    }//GEN-LAST:event_SettingsIconMouseEntered

    private void ChatsIconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ChatsIconMouseClicked
        ChatIconSep.setForeground(PRIMARY);
        SettingsIconSep.setForeground(Color.BLACK);
        ContactsSep.setForeground(Color.BLACK);
        initializeChatScrollPane();
    }//GEN-LAST:event_ChatsIconMouseClicked

    private void SettingsIconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SettingsIconMouseClicked
        ChatIconSep.setForeground(Color.BLACK);
        SettingsIconSep.setForeground(PRIMARY);
        ContactsSep.setForeground(Color.BLACK);
        initializeSettingsPane();
    }//GEN-LAST:event_SettingsIconMouseClicked

    private void ContactsIconMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ContactsIconMouseClicked
        ChatIconSep.setForeground(Color.BLACK);
        SettingsIconSep.setForeground(Color.BLACK);
        ContactsSep.setForeground(PRIMARY);
        initializeContactsPane();
    }//GEN-LAST:event_ContactsIconMouseClicked

    private void ContactsIconMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ContactsIconMouseEntered
        setBackground(new Color(250, 250, 250));
    }//GEN-LAST:event_ContactsIconMouseEntered

    private void ContactsIconMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ContactsIconMouseExited
        setBackground(Color.BLACK);
    }//GEN-LAST:event_ContactsIconMouseExited

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        sendCurrentMessage();
    }//GEN-LAST:event_jLabel1MouseClicked

    private void MessageTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_MessageTxtKeyPressed
        if(evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if(evt.isShiftDown()) {
                MessageTxt.insert("\n", MessageTxt.getCaretPosition());
            }else {
                evt.consume();
                sendCurrentMessage();
            }
        }
    }//GEN-LAST:event_MessageTxtKeyPressed
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Background;
    private javax.swing.JLabel BtnClose;
    private javax.swing.JSeparator ChatIconSep;
    private javax.swing.JPanel ChatPanel;
    private javax.swing.JScrollPane ChatScrollPane;
    private javax.swing.JLabel ChatsIcon;
    private javax.swing.JScrollPane ChatsWindowScrollPane;
    private javax.swing.JLabel ContactsIcon;
    private javax.swing.JSeparator ContactsSep;
    private javax.swing.JPanel Header;
    private javax.swing.JSeparator HorizontalSep;
    private javax.swing.JLabel Logo;
    private javax.swing.JPanel MainContent;
    private javax.swing.JPanel MessagePanel;
    private javax.swing.JTextArea MessageTxt;
    private javax.swing.JPanel NavigationPanel;
    private javax.swing.JPanel RightPanel;
    private javax.swing.JPanel ScrollPanePanel;
    private javax.swing.JLabel SettingsIcon;
    private javax.swing.JSeparator SettingsIconSep;
    private javax.swing.JSeparator VerticalSep;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblHeader;
    // End of variables declaration//GEN-END:variables
}
