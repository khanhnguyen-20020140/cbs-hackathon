package com.raven.springbootmanytomany.controller;

import com.raven.springbootmanytomany.dto.*;
import com.raven.springbootmanytomany.service.ChatGptService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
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
    public List<Feature> chatV2(@RequestParam String question) {
        return chatGptService.askSuggestion(question);
    }

    @GetMapping("/v3")
    public List<Suggestion> chatV3(@RequestParam String question) {
        return chatGptService.askCourseSuggestion(question);
    }

    @PostMapping("/v4")
    public List<UiTask> chatV4(@RequestBody TaskRequest request) {
        return chatGptService.askUiTaskSuggestion(request);
    }
}
