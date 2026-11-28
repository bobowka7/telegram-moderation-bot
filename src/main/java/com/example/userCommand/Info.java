package com.example.userCommand;

import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class Info extends MessageSender{
    
    public Info(TelegramClient telegramClient) {
    super(telegramClient);
    }
 
    public void info(Message message){
        long chatID = message.getChatId();
        String text = "На данный момент наш чат-Бот в процессе разработки. По всем вопросам к @bobowka7";
        sendMessage(chatID, text);
    }
}
