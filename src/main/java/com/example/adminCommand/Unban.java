package com.example.adminCommand;

import org.telegram.telegrambots.meta.api.methods.groupadministration.UnbanChatMember;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class Unban{
    private final TelegramClient telegramClient;
    public Unban(TelegramClient telegramClient){
        this.telegramClient = telegramClient;
    }

    public void unban(Message message){
        long chatID = message.getChatId();
        long senderID = message.getFrom().getId();
        Long userID;
        String text_unban;
        String text_replyError;
        String text_error;
        if(message.getReplyToMessage() != null){
            userID = message.getReplyToMessage().getFrom().getId();
            text_unban = "Администратор @"+message.getFrom().getUserName()+" разблокировал пользователя @"+message.getReplyToMessage().getFrom().getUserName();
            if(userID == senderID){
                text_error = "<b>Ошибка!</b> <i>Вы не в бане!</i>";
                SendMessage error_text = SendMessage
                .builder()
                .chatId(chatID)
                .text(text_error)
                .parseMode("HTML")
                .build();
            try {
                telegramClient.execute(error_text);
            } catch (TelegramApiException e) {
                System.out.println(e.getMessage());
            }
            return;
            }
            
            UnbanChatMember unban = UnbanChatMember
            .builder()
            .chatId(chatID)
            .userId(userID)
            .onlyIfBanned(true)
            .build();
            
            SendMessage unban_text = SendMessage
            .builder()
            .chatId(chatID)
            .text(text_unban)
            .parseMode("HTML")
            .build();

            try {
                telegramClient.execute(unban);
                telegramClient.execute(unban_text);
            } catch (TelegramApiException e) {
                System.out.println(e.getMessage());
            }
        } else{
            text_replyError = "Ошибка! Используйте команду ответом на сообщение!";
            SendMessage replyError_text = SendMessage
            .builder()
            .chatId(chatID)
            .text(text_replyError)
            .build();

            try {
                telegramClient.execute(replyError_text);
            } catch (TelegramApiException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
