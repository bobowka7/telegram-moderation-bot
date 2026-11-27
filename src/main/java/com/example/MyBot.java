package com.example;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class MyBot implements LongPollingSingleThreadUpdateConsumer{
    TelegramClient telegramClient;

    public MyBot(String botToken){
        telegramClient = new OkHttpTelegramClient(botToken);
    }

    public void consume(Update update){
        String start = "/start";
        String textStart = "Добро пожаловать!";
        if(update.hasMessage() && update.getMessage().hasText()){
            Long chatID = update.getMessage().getChatId();
            String userText = update.getMessage().getText();
                if(userText.equals(start)){
                    SendMessage message = SendMessage
                    .builder()
                    .chatId(chatID)
                    .text(textStart)
                    .build();

        try {telegramClient.execute(message); } 
        catch (TelegramApiException e) { System.out.println("Предусмотрено"); }
                } else if(userText.equals("/info")){
                    info(update);
            } else if(userText.equals("/rules")){
                rules(update);
            }
        }
    }

    public void info(Update update){
        String textInfo = "Данный бот создан для модерации чата @bu_chilli. На данный момент бот сырой, но со временем будет улучшаться!\n"+
        "По всем вопросам функционала бота обращайтесь - @bobowka7.";

        if(update.hasMessage() && update.getMessage().hasText()){
            Long chatID = update.getMessage().getChatId();
                        
            SendMessage message = SendMessage
            .builder()
            .chatId(chatID)
            .text(textInfo)
            .build();

        try { telegramClient.execute(message); } 
        catch (TelegramApiException e) { System.out.println("Предусмотрено"); }

            }
        }

    public void rules(Update update){
        String rulesText = "Правила нашего чата - в процессе...";
        if(update.hasMessage() && update.getMessage().hasText()){
            Long chatId = update.getMessage().getChatId();

            SendMessage message = SendMessage
            .builder()
            .chatId(chatId)
            .text(rulesText)
            .build();
        
        try { telegramClient.execute(message); } 
        catch (TelegramApiException e) { System.out.println("Предусмотрено"); }

        }
    }
    }