package com.example.adminCommand;

import org.telegram.telegrambots.meta.api.methods.groupadministration.BanChatMember;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class Ban {
    private final TelegramClient telegramClient;
    public Ban(TelegramClient telegramClient){
        this.telegramClient = telegramClient;
    } 

    public void ban(Message message){
        long chatID = message.getChatId();
        long userID;
        long senderID = message.getFrom().getId();
        String text2 = "<b>Ошибка!</b> <i>Используйте команду ответом на сообщение!</i>";
        String text3 = "<b>Ошибка!</b> <i>Вы пытаетесь заблокировать самого себя!</i>";
        if(message.getReplyToMessage() != null){
            userID = message.getReplyToMessage().getFrom().getId();
            String text = "Администратор @"+message.getFrom().getUserName()+" заблокировал пользователя @"+message.getReplyToMessage().getFrom().getUserName();
                if(userID == senderID){
                    SendMessage sms = SendMessage
                    .builder()
                    .chatId(chatID)
                    .text(text3)
                    .parseMode("HTML")
                    .build();

                try {
                    telegramClient.execute(sms);
                } catch (TelegramApiException e) {
                    System.out.println(e.getMessage());
                }
                return; }
                
            BanChatMember ban = BanChatMember
            .builder()
            .chatId(chatID)
            .userId(userID)
            .build();
            
            SendMessage sms2 = SendMessage
            .builder()
            .chatId(chatID)
            .text(text)
            .parseMode("HTML")
            .build();

            try {
                telegramClient.execute(ban);
                telegramClient.execute(sms2);
            } catch (TelegramApiException e) {
                System.out.println(e.getMessage());
            }

        } else{
            SendMessage sms3 = SendMessage
            .builder()
            .chatId(chatID)
            .text(text2)
            .parseMode("HTML")
            .build();

            try {
                telegramClient.execute(sms3);
            } catch (TelegramApiException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
