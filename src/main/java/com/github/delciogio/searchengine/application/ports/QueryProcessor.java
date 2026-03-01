package com.github.delciogio.searchengine.application.ports;

import java.util.List;

public interface QueryProcessor {
    List<String> process(String query, Tokenizer tokenizer);
}
