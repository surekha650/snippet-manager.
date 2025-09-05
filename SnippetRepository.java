package com.example.snippetmanager.repository;

import com.example.snippetmanager.entity.Snippet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SnippetRepository extends JpaRepository<Snippet, Long> {
    List<Snippet> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(String title, String content);
}
