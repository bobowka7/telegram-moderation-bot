package com.example.userCommand;

import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class Rules extends MessageSender{

    public Rules(TelegramClient telegramClient) {
    super(telegramClient);
    }

    public void rules(Message message){
        long chatID = message.getChatId();
        String text = "<i>Правила в процессе создания...</i>";
        sendMessage(chatID, text);
    
}}
