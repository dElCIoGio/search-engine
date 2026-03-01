package com.github.delciogio.searchengine.infrastructure.indexer;

import com.github.delciogio.searchengine.application.ports.Indexer;
import com.github.delciogio.searchengine.domain.Document;
import com.github.delciogio.searchengine.domain.Index;
import com.github.delciogio.searchengine.domain.Posting;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Locale;

@Component("tfIdfIndexer")
public class TFIDFIndexer implements Indexer {

    @Override
    public Index index(List<String> words, Document document) {

        String text = document.getTitle() + " " + document.getBody();

        Index index = new Index();

        for (String word : words) {

            int freq = count(word, text);

            index.addPosting(word, new Posting(word.toLowerCase(Locale.ROOT), document.getId(), freq));

        }

        return index;
    }

    private int count(String word, String text) {

        word = word.toLowerCase(Locale.ROOT);
        text = text.toLowerCase(Locale.ROOT);

        String[] textWords = text.split(" ");

        int c = 0;

        for (String w : textWords) {
            if (w.equals(word)) {
                c++;
            }
        }

        return c;
    }


}
