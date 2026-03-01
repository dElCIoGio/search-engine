package com.github.delciogio.searchengine.infrastructure.tokenizer;

import com.github.delciogio.searchengine.application.ports.Tokenizer;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.analysis.en.EnglishAnalyzer;
import org.apache.lucene.analysis.TokenStream;
import org.apache.lucene.analysis.tokenattributes.CharTermAttribute;

@Component("defaultTokenizer")
public class DefaultTokenizer implements Tokenizer {
    @Override
    public List<String> tokenize(String text) throws Exception {

        text = text.toLowerCase();

        text = removePunctuation(text);

        return removeStopWords(text);
    }

    private String removePunctuation(String text) {

        Pattern punctuationRegex = Pattern.compile("[a-zA-Z]+('[a-zA-Z]+)?");
        Matcher matcher = punctuationRegex.matcher(text);
        List<String> words = new ArrayList<>();

        while (matcher.find()) {
            words.add(matcher.group());
        }

        return String.join(" ", words);

    }

    private List<String> removeStopWords(String text) throws Exception  {

        Analyzer analyzer = new EnglishAnalyzer();

        TokenStream stream = analyzer.tokenStream("field", new StringReader(text));
        CharTermAttribute termAttr = stream.addAttribute(CharTermAttribute.class);

        List<String> result = new ArrayList<>();

        stream.reset();
        while (stream.incrementToken()) {
            result.add(termAttr.toString());
        }
        stream.end();
        stream.close();

        return result;
    }
}
