package com.itm.space.demodeploy.service;

import com.itm.space.demodeploy.http.TelegramSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class MessageSenderService {

    @Value("${props.project-name}")
    private String projectName;

    @Value("${props.tag}")
    private String tag;

    @Value("${props.author}")
    private String author;

    private final TelegramSender telegramSender;

    @Autowired
    MessageSenderService(TelegramSender telegramSender) {
        this.telegramSender = telegramSender;
    }

    public void sendMessage() {
        String message = "Приложение: " + projectName + "\n" + "Версия: " + tag + "\n" + "Автор: " + author;
        try {
            telegramSender.sendMessage(message);
        } catch (Exception e) {
            throw new RuntimeException();
        }
    }
}
