package com.example.linkedin.MapStruct.DTO;

import com.example.linkedin.Model.User;

public class MessageDto {
    private Integer messageId;
    private String messageText;
    private String createTime;
    private Integer userIdSender;
    private Integer userIdReceiver;
    private Integer chatId;

    public Integer getMessageId() {
        return messageId;
    }

    public void setMessageId(Integer messageId) {
        this.messageId = messageId;
    }

    public String getMessageText() {
        return messageText;
    }

    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public Integer getUserIdSender() {
        return userIdSender;
    }

    public void setUserIdSender(Integer userIdSender) {
        this.userIdSender = userIdSender;
    }

    public Integer getUserIdReceiver() {
        return userIdReceiver;
    }

    public void setUserIdReceiver(Integer userIdReceiver) {
        this.userIdReceiver = userIdReceiver;
    }

    public Integer getChatId() {
        return chatId;
    }

    public void setChatId(Integer chatId) {
        this.chatId = chatId;
    }
}
