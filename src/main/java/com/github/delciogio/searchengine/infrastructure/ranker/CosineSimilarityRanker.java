package com.github.delciogio.searchengine.infrastructure.ranker;


import com.github.delciogio.searchengine.application.ports.Ranker;
import com.github.delciogio.searchengine.application.ports.Storage;
import com.github.delciogio.searchengine.domain.DocumentMetadata;
import com.github.delciogio.searchengine.domain.Posting;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.*;


@Component("cosineSimilarityRanker")
public class CosineSimilarityRanker implements Ranker {

    private final Storage storage;

    public CosineSimilarityRanker(@Qualifier("memoryStorage") Storage storage) {
        this.storage = storage;
    }

    @Override
    public List<DocumentMetadata> rank(List<String> queryTerms, Storage storage) {
        int N = storage.getDocumentCount();
        if (N == 0) {
            return List.of();
        }

        Map<String, Double> dotProducts = new HashMap<>();
        double queryNormSq = 0.0;

        for (String term : queryTerms) {
            List<Posting> postings = storage.getPostings(term);
            if (postings.isEmpty()) {
                continue;
            }

            int df = postings.size();
            double idf = Math.log((double) (N + 1) / (df + 1)) + 1;

            // Query term weight: tf=1 for each query term occurrence, so weight = (1 + log(1)) * idf = idf
            double queryWeight = idf;
            queryNormSq += queryWeight * queryWeight;

            for (Posting posting : postings) {
                double docWeight = (1 + Math.log(posting.getFrequency())) * idf;
                dotProducts.merge(posting.getDocId(), queryWeight * docWeight, Double::sum);
            }
        }

        if (dotProducts.isEmpty()) {
            return List.of();
        }

        double queryNorm = Math.sqrt(queryNormSq);

        List<DocumentMetadata> results = new ArrayList<>();
        for (Map.Entry<String, Double> entry : dotProducts.entrySet()) {
            String docId = entry.getKey();
            double dotProduct = entry.getValue();
            double docNorm = storage.getDocumentScore(docId);

            if (docNorm == 0.0 || queryNorm == 0.0) {
                continue;
            }

            double score = dotProduct / (queryNorm * docNorm);
            DocumentMetadata meta = new DocumentMetadata(storage.getDocument(docId), score);
            results.add(meta);
        }

        results.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));
        return results;
    }
}
