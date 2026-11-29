package com.example;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import com.example.adminCommand.Ban;
import com.example.adminCommand.Kick;
import com.example.adminCommand.Unban;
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
    private final Kick kick;
    private final Ban ban;
    private final Unban unban;

    public MyBot(String botToken) {
    telegramClient = new OkHttpTelegramClient(botToken);

    start = new Start(telegramClient);
    rules = new Rules(telegramClient);
    info = new Information(telegramClient);
    help = new Help(telegramClient);
    kick = new Kick(telegramClient);
    ban = new Ban(telegramClient);
    unban = new Unban(telegramClient);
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
            else if(userText.equals("/kick")){
                kick.kick(update.getMessage());}
            else if(userText.equals("/ban")){
                ban.ban(update.getMessage());}
            else if(userText.equals("/unban")){
                unban.unban(update.getMessage());}
            
}}}