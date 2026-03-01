package com.github.delciogio.searchengine.web.controllers;

import com.github.delciogio.searchengine.application.service.Searcher;
import com.github.delciogio.searchengine.domain.DocumentMetadata;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    private final Searcher searcher;

    public HomeController(Searcher searcher) {
        this.searcher = searcher;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Home Page");
        return "home/index";
    }

    @PostMapping("/search")
    public String search(@RequestParam String query, Model model) {
        List<DocumentMetadata> results = searcher.search(query);
        model.addAttribute("results", results);
        return "home/results :: results";
    }
}
