package com.example.hamkor.dto;

import java.time.LocalDateTime;

public class ChatDto {

    private String chatSender;
    private String chatReceiver;
    private String chatMessage;
    private LocalDateTime chatTime;

    public ChatDto() {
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
