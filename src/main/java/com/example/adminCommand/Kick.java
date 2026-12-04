package com.example.adminCommand;
import org.telegram.telegrambots.meta.api.methods.groupadministration.BanChatMember;
import org.telegram.telegrambots.meta.api.methods.groupadministration.UnbanChatMember;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class Kick{
    private final TelegramClient telegramClient;
    public Kick(TelegramClient telegramClient) {
    this.telegramClient = telegramClient;
    }
    

    public void kick(Message message){
        long chatID = message.getChatId();
        long senderID = message.getFrom().getId();
        String text_replyError = "<b>Ошибка!</b> <i>Используйте команду ответом на сообщение!</i>";
        String text_error = "<b>Ошибка!</b> <i>Вы пытаетесь кикнуть самого себя!</i>";
        if(message.getReplyToMessage() != null){
            long userID = message.getReplyToMessage().getFrom().getId();
            String text_kick = "Пользователь @"+message.getFrom().getUserName()+" кикнул пользователя @"+message.getReplyToMessage().getFrom().getUserName();
            if(userID == senderID){
                SendMessage error_text = SendMessage
                    .builder()
                    .chatId(chatID)
                    .text(text_error)
                    .parseMode("HTML")
                    .build();

            try {
                telegramClient.execute(error_text);
            } catch (TelegramApiException e) {
                System.out.println(e.getMessage());
            }
                return; 
            }
            
            BanChatMember ban = BanChatMember
            .builder()
            .chatId(chatID)
            .userId(userID)
            .build();

            UnbanChatMember unban = UnbanChatMember
            .builder()
            .chatId(chatID)
            .userId(userID)
            .build();

            SendMessage kick_text = SendMessage
            .builder()
            .chatId(chatID)
            .text(text_kick)
            .build();
        
        try {
            telegramClient.execute(ban);
            telegramClient.execute(unban);
            telegramClient.execute(kick_text);
        } catch (TelegramApiException e) {
            System.out.println(e.getMessage());
        }

        } else{
            SendMessage replyError_text = SendMessage
            .builder()
            .chatId(chatID)
            .text(text_replyError)
            .parseMode("HTML")
            .build();

        try {
            telegramClient.execute(replyError_text);
        } catch (TelegramApiException e) {
            System.out.println(e.getMessage());
            }
        }
    }
}