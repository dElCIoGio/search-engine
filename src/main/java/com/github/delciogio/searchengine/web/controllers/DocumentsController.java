package com.github.delciogio.searchengine.web.controllers;

import com.github.delciogio.searchengine.application.service.DocumentProcessor;
import com.github.delciogio.searchengine.domain.Document;
import com.github.delciogio.searchengine.domain.DocumentFactory;
import com.github.delciogio.searchengine.domain.Source;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/documents")
public class DocumentsController {

    private final DocumentProcessor processor;

    public DocumentsController(DocumentProcessor processor) {
        this.processor = processor;
    }

    @GetMapping
    public String documents(Model model) {
        model.addAttribute("title", "My Documents");
        model.addAttribute("documents", processor.getAllDocuments());
        return "documents/index";
    }

    @GetMapping("/{id}")
    public String showDocument(@PathVariable String id, Model model) {
        Document document = processor.getDocument(id);
        model.addAttribute("title", document.getTitle());
        model.addAttribute("document", document);
        return "documents/show";
    }

    @GetMapping("/new")
    public String newDocument(Model model) {
        model.addAttribute("title", "New Document");
        return "documents/new";
    }

    @PostMapping
    public String createDocument(
            @RequestParam String title,
            @RequestParam String body,
            @RequestParam Source source,
            @RequestParam(required = false, defaultValue = "") String tags) {

        List<String> tagList = Arrays.stream(tags.split(","))
                .map(String::trim)
                .filter(t -> !t.isEmpty())
                .toList();

        Document document = DocumentFactory.create(title, body, source, tagList);
        processor.addDocument(document);

        return "redirect:/";
    }
}
