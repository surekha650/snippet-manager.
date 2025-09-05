package com.example.snippetmanager.service;

import com.example.snippetmanager.entity.Snippet;
import com.example.snippetmanager.repository.SnippetRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SnippetService {

    private final SnippetRepository repository;

    public SnippetService(SnippetRepository repository) {
        this.repository = repository;
    }

    public List<Snippet> findAll() {
        return repository.findAll();
    }

    public void save(Snippet snippet) {
        repository.save(snippet);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public List<Snippet> search(String keyword) {
        return repository.findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(keyword, keyword);
    }
}
