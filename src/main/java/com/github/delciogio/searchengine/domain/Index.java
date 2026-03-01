package com.github.delciogio.searchengine.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Index {

    private final Map<String, List<Posting>> index = new HashMap<>();

    public void addPosting(String word, Posting posting) {
        index.computeIfAbsent(word, k -> new ArrayList<>()).add(posting);
    }

    public Map<String, List<Posting>> getIndex() {
        return index;
    }

    public List<Posting> getPostings(String word) {
        return index.get(word);
    }

    public Posting getPosting(String word, String postingId) {
        List<Posting> postings = index.get(word);

        if (postings == null) {
            return null;
        }

        for (Posting posting : postings) {
            if (posting.getDocId().equals(postingId)) {
                return posting;
            }
        }
        return null;
    }

    public void removePosting(String word, Posting posting) {
        index.get(word).remove(posting);
    }

    public Set<String> keySet() {
        return index.keySet();
    }

}
