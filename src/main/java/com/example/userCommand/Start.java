package com.example.userCommand;

import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class Start extends MessageSender {
    public Start(TelegramClient telegramClient) {
    super(telegramClient);
    }

    public void start(Message message){
        long chatID = message.getChatId();
        String text = "Добро пожаловать!";
        if(message.hasText() && message.getText().equals("/start")){
            sendMessage(chatID, text);
        }
    }

}