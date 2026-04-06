package com.learn.ml.config;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class SimpleInMemoryChatMemory implements ChatMemory {
        private final Map<String, List<Message>> store = new ConcurrentHashMap<>();

        @Override
        public void add(String conversationId, List<Message> messages) {
            store.computeIfAbsent(conversationId, k -> new ArrayList<>()).addAll(messages);
        }

        @Override
        public List<Message> get(String conversationId, int lastN) {
            List<Message> messages = store.getOrDefault(conversationId, new ArrayList<>());
            if (messages.size() <= lastN) {
                return messages;
            }
            return messages.subList(messages.size() - lastN, messages.size());
        }

        @Override
        public void clear(String conversationId) {
            store.remove(conversationId);
        }
    
}
