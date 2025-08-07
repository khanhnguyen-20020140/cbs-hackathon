package com.raven.springbootmanytomany.controller;

import com.raven.springbootmanytomany.dto.Investment;
import com.raven.springbootmanytomany.dto.Suggestion;
import com.raven.springbootmanytomany.service.ChatGptService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatGptService chatGptService;

    public ChatController(ChatGptService chatGptService) {
        this.chatGptService = chatGptService;
    }

    @GetMapping
    public List<Investment> chat(@RequestParam String question) {
        return chatGptService.askAndParseInvestments(question);
    }

    @GetMapping("/v2")
    public List<Suggestion> chatV2(@RequestParam String question) {
        return chatGptService.askSuggestion(question);
    }
}
