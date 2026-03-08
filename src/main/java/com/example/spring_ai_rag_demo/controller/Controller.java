package com.example.spring_ai_rag_demo.controller;

import com.example.spring_ai_rag_demo.client.RAGClient;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rag")
public class Controller {

    private final RAGClient ragClient;

    public Controller(RAGClient ragClient) {
        this.ragClient = ragClient;
    }

    @GetMapping("/ask")
    public String askToRAG(@RequestParam String message, @RequestHeader String username) {
        System.out.println("Received message: " + message + " from user: " + username);
        return ragClient.askToRAG(message, username);
    }
}
