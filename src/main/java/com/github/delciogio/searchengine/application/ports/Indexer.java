package com.github.delciogio.searchengine.application.ports;

import com.github.delciogio.searchengine.domain.Document;
import com.github.delciogio.searchengine.domain.Index;

import java.util.List;

public interface Indexer {

    Index index(List<String> words, Document document);


}


