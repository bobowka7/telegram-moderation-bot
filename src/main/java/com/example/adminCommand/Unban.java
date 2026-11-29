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
        String text;
        String text2;
        String text3;
        if(message.getReplyToMessage() != null){
            userID = message.getReplyToMessage().getFrom().getId();
            text = "Администратор @"+message.getFrom().getUserName()+" разблокировал пользователя @"+message.getReplyToMessage().getFrom().getUserName();
            if(userID == senderID){
                text3 = "<b>Ошибка!</b> <i>Вы не в бане!</i>";
                SendMessage message1 = SendMessage
                .builder()
                .chatId(chatID)
                .text(text3)
                .parseMode("HTML")
                .build();
            try {
                telegramClient.execute(message1);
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
            
            SendMessage message2 = SendMessage
            .builder()
            .chatId(chatID)
            .text(text)
            .parseMode("HTML")
            .build();

            try {
                telegramClient.execute(unban);
                telegramClient.execute(message2);
            } catch (TelegramApiException e) {
                System.out.println(e.getMessage());
            }
        } else{
            text2 = "Ошибка! Используйте команду ответом на сообщение!";
            SendMessage message3 = SendMessage
            .builder()
            .chatId(chatID)
            .text(text2)
            .build();

            try {
                telegramClient.execute(message3);
            } catch (TelegramApiException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
