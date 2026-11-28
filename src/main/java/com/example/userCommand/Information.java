package com.example.userCommand;

import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class Information extends MessageSender{
    public Information(TelegramClient telegramClient) {
    super(telegramClient);
    }

    public void info(Message message){
        long chatID = message.getChatId();
        long userID ;
        String nickName;
        String userName;
        String text;
        if(message.getReplyToMessage() != null){
            nickName = message.getReplyToMessage().getFrom().getFirstName();
            userName = message.getReplyToMessage().getFrom().getUserName();
            userID = message.getReplyToMessage().getFrom().getId();
            text = "<i>Имя пользователя:</i> " + nickName + "\n<i>Username пользователя:</i> @" + userName + "\n<i>ID пользователя: </i>" + "<code>"+userID+"</code>"; 
        }else{
            nickName = message.getFrom().getFirstName();
            userName = message.getFrom().getUserName();
            userID = message.getFrom().getId();
            text = "<i>Ваш nickName: </i>" + nickName + "\n<i>Ваш userName:</i> @" + userName + "\n<i>Ваш ID:</i> " + "<code>"+userID+"</code>";    
        }
        sendMessage(chatID, text);
}   
}