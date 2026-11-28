package com.example.userCommand;

import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class Help extends MessageSender{
    
    public Help(TelegramClient telegramClient) {
        super(telegramClient);
    }

    public void help(Message message){
        long chatID = message.getChatId();
        String text = """
                        Бот создан для модерации чата @bu_chilli.

                        Доступные команды в боте:
                        <i>start</i> - Запустить бота.
                        <i>help</i> - Помощь в использовании бота.
                        <i>info</i> - Информация о себе или другом участнике.
                        <i>rules</i> - Правила чата.
                        """;
        sendMessage(chatID, text); 
    }
    
}
