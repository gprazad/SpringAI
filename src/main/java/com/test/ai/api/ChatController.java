package com.test.ai.api;

import com.test.ai.generate.ChatService;
import com.test.ai.generate.Quote;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatService service;
    private Logger log = LoggerFactory.getLogger(ChatController.class);
    public ChatController(ChatService service) {
        this.service = service;
    }

    @GetMapping( "/prompt")
    ResponseEntity<String> conversePrompt(@RequestParam(name = "query") String query) {
        log.info("Query : {}",query);
        return ResponseEntity.ok(service.queryChat(query));
    }

    @GetMapping( "/quote")
    ResponseEntity<Quote> generateQuote(@RequestParam(name = "topic") String topic) {
        log.info("Quote topic : {}",topic);
        return ResponseEntity.ok(service.generateQuote(topic));
    }
}
