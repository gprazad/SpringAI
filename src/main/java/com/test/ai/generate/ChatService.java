package com.test.ai.generate;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ChatService {
    private final ChatClient chatClient;
    private final static PromptTemplate QUOTE_TEMPLATE
            = new PromptTemplate("Find a quote on {topic}");
    public ChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();   // no idea it is talking to Ollama
    }
    public String queryChat(String query) {
        return chatClient.prompt().user(query).call().content();
    }

    public Quote generateQuote(String topic) {
        Prompt prompt = QUOTE_TEMPLATE
                .create(Map.of("topic", topic));
        return chatClient
                .prompt(prompt)
                .call()
                .entity(Quote.class);
    }

}
