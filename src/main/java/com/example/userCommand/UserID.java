package com.example.userCommand;

import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class UserID extends MessageSender{
    public UserID(TelegramClient telegramClient) {
    super(telegramClient);
    }

    public void userID(Message message){
        long chatID = message.getChatId();
        long userID = message.getFrom().getId();
        String text = "Ваш ID: "+"<code>"+userID+"</code>";
        sendMessage(chatID, text);
}   
}
