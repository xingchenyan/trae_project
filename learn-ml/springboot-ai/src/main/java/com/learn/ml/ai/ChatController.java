package com.learn.ml.ai;

import org.springframework.web.bind.annotation.*;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;

import reactor.core.publisher.Flux;

import lombok.AllArgsConstructor;

import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient chatClient;

    @GetMapping(value = "/send", produces = "text/html;charset=UTF-8")
    public Flux<String> sendChat(
            @RequestParam("message") String message,
            @RequestParam(value = "chatId", required = false) String chatId) {
        String finalChatId = (chatId == null || chatId.isEmpty())
                ? UUID.randomUUID().toString()
                : chatId;
        return chatClient.prompt()
                .user(message)
                .advisors(a -> a.param(MessageChatMemoryAdvisor.CHAT_MEMORY_CONVERSATION_ID_KEY, finalChatId))
                .stream()
                .content();
    }
}
