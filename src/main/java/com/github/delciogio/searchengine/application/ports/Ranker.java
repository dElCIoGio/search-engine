package com.github.delciogio.searchengine.application.ports;

import com.github.delciogio.searchengine.domain.DocumentMetadata;

import java.util.List;

public interface Ranker {
    List<DocumentMetadata> rank(List<String> queryTerms, Storage storage);
}
