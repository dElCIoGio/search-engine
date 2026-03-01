package com.github.delciogio.searchengine.domain;

import com.github.delciogio.searchengine.common.utils.IdEngine;

import java.time.LocalDateTime;
import java.util.List;

public class Document {

    private String id;
    private String title;
    private String body;

    private Source source;
    private LocalDateTime createdAt;
    private List<String> tags;

    Document(String title, String body, Source source, List<String> tags) {
        this.id = IdEngine.generateId();
        this.title = title;
        this.body = body;
        this.source = source;
        this.createdAt = LocalDateTime.now();
        this.tags = tags;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public Source getSource() {
        return source;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<String> getTags() {
        return tags;
    }

}
