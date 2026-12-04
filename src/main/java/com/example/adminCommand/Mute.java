package com.example.adminCommand;

import org.telegram.telegrambots.meta.api.methods.groupadministration.RestrictChatMember;
import org.telegram.telegrambots.meta.api.objects.ChatPermissions;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class Mute {
    private final TelegramClient telegramClient;
    public Mute(TelegramClient telegramClient){
        this.telegramClient = telegramClient;
    }

    public void mute(Message message){
        Long chatID = message.getChatId();
        Long userID;
        if(message.getReplyToMessage() != null){
            userID = message.getReplyToMessage().getFrom().getId();
            ChatPermissions permissions= new ChatPermissions();
            permissions.getCanSendMessages();

            RestrictChatMember mute = RestrictChatMember
            .builder()
            .chatId(chatID)
            .userId(userID)
            .permissions(permissions)
            .build();

            try {
                telegramClient.execute(mute);
            } catch (TelegramApiException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
