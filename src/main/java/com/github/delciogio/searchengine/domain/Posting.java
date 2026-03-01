package com.github.delciogio.searchengine.domain;

public class Posting {

    private String term;
    private String docId;
    private int frequency;

    public Posting(String term, String docId, int frequency) {
        this.term = term;
        this.docId = docId;
        this.frequency = frequency;
    }

    public String getTerm() {
        return term;
    }

    public String getDocId() {
        return docId;
    }

    public int getFrequency() {
        return frequency;
    }

}
