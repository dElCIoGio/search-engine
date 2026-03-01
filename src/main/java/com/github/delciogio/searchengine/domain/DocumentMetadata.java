package com.github.delciogio.searchengine.domain;

public class DocumentMetadata {

    private final Document document;
    private double score;


    public DocumentMetadata(Document document, double score) {
        this.document = document;
        this.score = score;
    }

    public Document getDocument() {
        return document;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }
}
