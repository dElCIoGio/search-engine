package com.github.delciogio.searchengine.application.service;

import com.github.delciogio.searchengine.application.ports.Ranker;
import com.github.delciogio.searchengine.application.ports.Storage;
import com.github.delciogio.searchengine.application.ports.Tokenizer;
import com.github.delciogio.searchengine.domain.DocumentMetadata;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Searcher {

    private final Tokenizer tokenizer;
    private final Ranker ranker;
    private final Storage storage;

    public Searcher(
            @Qualifier("defaultTokenizer") Tokenizer tokenizer,
            @Qualifier("cosineSimilarityRanker") Ranker ranker,
            @Qualifier("memoryStorage") Storage storage) {
        this.tokenizer = tokenizer;
        this.ranker = ranker;
        this.storage = storage;
    }

    public List<DocumentMetadata> search(String query) {
        try {
            List<String> terms = tokenizer.tokenize(query.toLowerCase());
            return ranker.rank(terms, storage);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
