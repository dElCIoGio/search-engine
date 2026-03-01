package com.github.delciogio.searchengine.infrastructure.storage;


import com.github.delciogio.searchengine.application.ports.Storage;
import com.github.delciogio.searchengine.domain.Document;
import com.github.delciogio.searchengine.domain.DocumentMetadata;
import com.github.delciogio.searchengine.domain.Index;
import com.github.delciogio.searchengine.domain.Posting;
import java.util.*;

public class MemoryStorage implements Storage {

    private final HashMap<String, DocumentMetadata> documentsStorage;
    private final Index index;

    public MemoryStorage() {
        this.documentsStorage = new HashMap<>();
        this.index = new Index();
    }

    @Override
    public Document getDocument(String id) {
        return documentsStorage.get(id).getDocument();
    }

    @Override
    public void saveDocument(String documentId, DocumentMetadata data) {
        documentsStorage.put(documentId, data);
    }

    @Override
    public void deleteDocument(String id) {
        documentsStorage.remove(id);
    }

    @Override
    public boolean addPosting(String word, Posting posting) {
        index.addPosting(word, posting);
        return true;
    }

    @Override
    public Posting getPosting(String word, String postingId) {
        return index.getPosting(word, postingId);
    }

    @Override
    public int getDocumentCount() {
        return documentsStorage.size();
    }

    @Override
    public void updateDocumentScore(String docId, double score) {
        documentsStorage.get(docId).setScore(score);
    }

    @Override
    public List<Posting> getPostings(String word) {
        List<Posting> postings = index.getPostings(word);
        return postings != null ? postings : List.of();
    }

    @Override
    public Set<String> getIndexedTerms() {
        return index.keySet();
    }

    @Override
    public double getDocumentScore(String id) {
        return documentsStorage.get(id).getScore();
    }

    @Override
    public List<DocumentMetadata> getAllDocuments() {
        return new ArrayList<>(documentsStorage.values());
    }
}
