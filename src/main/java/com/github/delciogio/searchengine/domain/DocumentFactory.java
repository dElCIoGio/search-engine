package com.github.delciogio.searchengine.domain;

import java.util.List;

public class DocumentFactory {

    public static Document create(String title, String body, Source source, List<String> tags) {
        return new Document(title, body, source, tags);
    }
}
