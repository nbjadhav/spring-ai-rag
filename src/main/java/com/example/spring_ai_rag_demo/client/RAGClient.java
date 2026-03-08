package com.example.spring_ai_rag_demo.client;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import javax.naming.directory.SearchResult;
import java.util.List;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@Service
public class RAGClient {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    @Value("classpath:prompts/systemDataPrompt.st")
    private Resource resource;

    public RAGClient(ChatClient chatClient, VectorStore vectorStore) {
        this.chatClient = chatClient;
        this.vectorStore = vectorStore;
    }

    public String askToRAG(String prompt, String username) {
        // R - Retrieval query
        SearchRequest searchRequest = SearchRequest.builder()
                .query(prompt)
                .topK(5)
                .similarityThreshold(0.5)
                .build();
        // A - Augmentation - Get relevant documents based on the query
       List<Document> documents = vectorStore.similaritySearch(searchRequest);

       List<String> similarResults  =
               documents
               .stream()
               .map(Document::getText)
                .toList();

       // G - Generation - Generate response using the retrieved documents and the user query
        return chatClient
                .prompt()
                .system(promptSystemSpec ->
                        promptSystemSpec
                                .text(resource)
                                .param("documents", similarResults))
                .advisors(adviceSpec ->
                        adviceSpec.param(CONVERSATION_ID, username)
                )
                .user(prompt)
                .call()
                .content();
    }

}
