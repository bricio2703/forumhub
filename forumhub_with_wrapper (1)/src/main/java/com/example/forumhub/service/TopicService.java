package com.example.forumhub.service;

import com.example.forumhub.domain.Topic;
import com.example.forumhub.dto.TopicCreateDTO;
import com.example.forumhub.repository.TopicRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TopicService {
    private final TopicRepository repo;
    public TopicService(TopicRepository repo) { this.repo = repo; }

    @Transactional
    public Topic create(TopicCreateDTO dto, Authentication auth) {
        LocalDateTime now = LocalDateTime.now();
        Topic t = Topic.builder()
                .title(dto.title())
                .message(dto.message())
                .author(auth == null ? "anonymous" : auth.getName())
                .createdAt(now).updatedAt(now).build();
        return repo.save(t);
    }

    @Transactional(readOnly=true)
    public List<Topic> findAll() { return repo.findAll(); }

    @Transactional(readOnly=true)
    public Topic findById(Long id) { return repo.findById(id).orElseThrow(() -> new RuntimeException("Not found")); }

    @Transactional
    public Topic update(Long id, TopicCreateDTO dto, Authentication auth) {
        Topic t = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        if (!t.getAuthor().equals(auth.getName())) throw new RuntimeException("Not allowed");
        t.setTitle(dto.title()); t.setMessage(dto.message()); t.setUpdatedAt(LocalDateTime.now());
        return t;
    }

    @Transactional
    public void delete(Long id, Authentication auth) {
        Topic t = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        if (!t.getAuthor().equals(auth.getName())) throw new RuntimeException("Not allowed");
        repo.delete(t);
    }
}
