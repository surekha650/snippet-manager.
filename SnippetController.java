package com.example.snippetmanager.controller;

import com.example.snippetmanager.entity.Snippet;
import com.example.snippetmanager.service.SnippetService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SnippetController {

    private final SnippetService service;

    public SnippetController(SnippetService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String viewHomePage(Model model, @RequestParam(value = "search", required = false) String search) {
        if (search != null && !search.isEmpty()) {
            model.addAttribute("snippets", service.search(search));
        } else {
            model.addAttribute("snippets", service.findAll());
        }
        model.addAttribute("snippet", new Snippet());
        return "snippets";
    }

    @PostMapping("/add")
    public String addSnippet(@ModelAttribute Snippet snippet) {
        service.save(snippet);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteSnippet(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/";
    }
}
