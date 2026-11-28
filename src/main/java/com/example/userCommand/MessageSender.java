package com.example.userCommand;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class MessageSender {
    private final TelegramClient telegramClient;
    public MessageSender(TelegramClient telegramClient) {
    this.telegramClient = telegramClient;
    }

    public void sendMessage(Long chatId, String text){
        SendMessage message = SendMessage
        .builder()
        .chatId(chatId)
        .text(text)
        .parseMode("HTML")
        .build();

        try {
            telegramClient.execute(message);
        } catch (TelegramApiException e) {
            System.out.println("Предусмотрено");
        }
    }
}
