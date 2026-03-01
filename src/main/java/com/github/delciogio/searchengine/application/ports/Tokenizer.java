package com.github.delciogio.searchengine.application.ports;

import java.util.List;

public interface Tokenizer {
    List<String> tokenize(String text) throws Exception;
}

