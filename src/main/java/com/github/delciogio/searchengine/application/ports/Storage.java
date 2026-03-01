package com.github.delciogio.searchengine.application.ports;


import com.github.delciogio.searchengine.domain.Document;
import com.github.delciogio.searchengine.domain.DocumentMetadata;
import com.github.delciogio.searchengine.domain.Posting;

import java.util.List;
import java.util.Set;

public interface Storage {
    Document getDocument(String id);
    void saveDocument(String documentId, DocumentMetadata data);
    void deleteDocument(String id);
    boolean addPosting(String word, Posting posting);
    Posting getPosting(String word, String postingId);
    int getDocumentCount();
    void updateDocumentScore(String id, double score);

    List<Posting> getPostings(String word);
    Set<String> getIndexedTerms();
    double getDocumentScore(String id);
    List<DocumentMetadata> getAllDocuments();
}
