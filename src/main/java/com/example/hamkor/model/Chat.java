package com.example.hamkor.model;

import java.time.LocalDateTime;

public class Chat {

    private Long id;
    private String chatSender;
    private String chatReceiver;
    private String chatMessage;
    private LocalDateTime chatTime;

    public Chat() {
    }

    public Chat(Long id, String chatSender, String chatReceiver, String chatMessage, LocalDateTime chatTime) {
        this.id = id;
        this.chatSender = chatSender;
        this.chatReceiver = chatReceiver;
        this.chatMessage = chatMessage;
        this.chatTime = chatTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getChatSender() {
        return chatSender;
    }

    public void setChatSender(String chatSender) {
        this.chatSender = chatSender;
    }

    public String getChatReceiver() {
        return chatReceiver;
    }

    public void setChatReceiver(String chatReceiver) {
        this.chatReceiver = chatReceiver;
    }

    public String getChatMessage() {
        return chatMessage;
    }

    public void setChatMessage(String chatMessage) {
        this.chatMessage = chatMessage;
    }

    public LocalDateTime getChatTime() {
        return chatTime;
    }

    public void setChatTime(LocalDateTime chatTime) {
        this.chatTime = chatTime;
    }
}
