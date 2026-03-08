package com.example.spring_ai_rag_demo.rag;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PDFContentVectorDataLoader {

    private final VectorStore vectorStore;

    @Value("classpath:javatechie_employee_handbook_rag_demo.pdf")
    private Resource pdfResource;

    public PDFContentVectorDataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void loadPDFContentToVectorStore(){

        TikaDocumentReader tikaDocumentReader = new TikaDocumentReader(pdfResource);
        List<Document> documents = tikaDocumentReader.get();

        TextSplitter textSplitter = TokenTextSplitter
                .builder()
                .withChunkSize(20)
                .withMaxNumChunks(200)
                .build(); // create tokenTextSplitter with chunk size of 20 and max number of chunks as 200

        List<Document> documentChunks = textSplitter.split(documents); // Split the documents into smaller chunks
        vectorStore.add(documentChunks);
    }
}
