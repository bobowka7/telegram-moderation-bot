package com.example;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import com.example.userCommand.Help;
import com.example.userCommand.Information;
import com.example.userCommand.Rules;
import com.example.userCommand.Start;

public class MyBot implements LongPollingSingleThreadUpdateConsumer{
    TelegramClient telegramClient;
    private final Start start;
    private final Rules rules;
    private final Information info;
    private final Help help;

    public MyBot(String botToken) {
    telegramClient = new OkHttpTelegramClient(botToken);

    start = new Start(telegramClient);
    rules = new Rules(telegramClient);
    info = new Information(telegramClient);
    help = new Help(telegramClient);
    }

    @Override
    public void consume(Update update){
        if(update.hasMessage() && update.getMessage().hasText()){
            String userText = update.getMessage().getText();
            if(userText.equals("/start")){
                start.start(update.getMessage());}
            else if(userText.equals("/help")){
                help.help(update.getMessage());}
            else if(userText.equals("/info")){
                info.info(update.getMessage());}
            else if(userText.equals("/rules")){
                rules.rules(update.getMessage());}
            
}}}