package com.example.spring_ai_rag_demo.rag;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StaticDataVectorDataLoader {

    private final VectorStore vectoreStore;

    public StaticDataVectorDataLoader(VectorStore vectoreStore) {
        this.vectoreStore = vectoreStore;
    }

    @PostConstruct
    public void loadData() {
        //Load data from DB or any other source and add to vector store
        List<Document> documents = List.of(
                new Document("Spring AI is used for building AI applications in Spring Boot."),
                new Document("RAG means Retrieval Augmented Generation."),
                new Document("Vector databases store embeddings for semantic search.")
        );
       vectoreStore.add(documents);
    }
}
