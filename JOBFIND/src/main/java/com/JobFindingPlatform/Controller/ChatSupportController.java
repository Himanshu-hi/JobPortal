package com.JobFindingPlatform.Controller;


import com.JobFindingPlatform.Entity.ChatSupport;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/support")
public class ChatSupportController {

    @MessageMapping("/SendMessage")
    @SendTo("/topic/message")
    public ChatSupport sendMessage(ChatSupport message){
        message.setTimeStamp(LocalDateTime.now());
        return message;
    }

}
