package com.github.delciogio.searchengine.application.service;


import com.github.delciogio.searchengine.application.ports.Indexer;
import com.github.delciogio.searchengine.application.ports.Storage;
import com.github.delciogio.searchengine.application.ports.Tokenizer;
import com.github.delciogio.searchengine.domain.Document;
import com.github.delciogio.searchengine.domain.DocumentMetadata;
import com.github.delciogio.searchengine.domain.Index;
import com.github.delciogio.searchengine.domain.Posting;
import java.util.Set;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DocumentProcessor {

    private final Storage storage;
    private final Indexer indexer;
    private final Tokenizer tokenizer;

    public DocumentProcessor(
            @Qualifier("memoryStorage") Storage storage,
            @Qualifier("tfIdfIndexer") Indexer indexer,
            @Qualifier("defaultTokenizer") Tokenizer tokenizer) {
        this.storage = storage;
        this.indexer = indexer;
        this.tokenizer = tokenizer;
    }

    public void addDocument(Document document) {

        String text = document.getTitle() + " " + document.getBody();

        try {
            List<String> words = tokenizer.tokenize(text.toLowerCase());
            Index index = indexer.index(words, document);


            for (String word: index.keySet()) {
                List<Posting> postings = index.getPostings(word);
                addPosting(word, postings.getFirst());
            }

            DocumentMetadata meta = new DocumentMetadata(
                    document,
                    0
            );

            saveDocument(meta);

            Map<String, Double> sumSQ = getDocumentsNorm();
            updateNorm(sumSQ);


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private Map<String, Double> getDocumentsNorm() {

        Set<String> terms = storage.getIndexedTerms();

        Map<String, Double> sumSQ = new HashMap<>();
        int N = storage.getDocumentCount();

        for (String word: terms) {
            List<Posting> postings = storage.getPostings(word);
            int df = postings.size();

            double idf = Math.log((double) (N + 1) / (df + 1)) + 1;

            for (Posting posting: postings) {

                double tfWeight = 1 + Math.log(posting.getFrequency());
                double w = tfWeight * idf;

                sumSQ.put(
                        posting.getDocId(),
                        Math.sqrt(sumSQ.getOrDefault(posting.getDocId(), 0.0) + w * w)
                );

            }
        }

        return sumSQ;

    }

    private void updateNorm(Map<String, Double> sumSQ) {

        for (String docId: sumSQ.keySet()) {
            storage.updateDocumentScore(docId, sumSQ.get(docId));
        }

    }

    public List<DocumentMetadata> getAllDocuments() {
        return storage.getAllDocuments();
    }

    public Document getDocument(String documentId) {
        return storage.getDocument(documentId);
    }

    public boolean saveDocument(DocumentMetadata document) {

        storage.saveDocument(document.getDocument().getId(), document);

        return true;
    }

    public boolean addPosting(String word, Posting posting) {

        Posting existingPosting = storage.getPosting(word, posting.getDocId());
        if (existingPosting != null) {
            return false;
        }

        storage.addPosting(word, posting);

        return true;
    }

}
