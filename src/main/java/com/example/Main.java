package com.example;

import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class Main {
   public static void main(String[] args) {
        TelegramBotsLongPollingApplication bot = new TelegramBotsLongPollingApplication();
        String botToken = System.getenv("BOT_TOKEN");
        if (botToken == null || botToken.isBlank()) {
        throw new IllegalStateException("Переменная BOT_TOKEN не найдена");
        }
        try {
            bot.registerBot(botToken, new MyBot(botToken));
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
        
        try {
            Thread.currentThread().join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
   }
}
