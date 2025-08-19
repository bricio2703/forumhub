package com.example.forumhub.controller;

import com.example.forumhub.domain.Topic;
import com.example.forumhub.dto.TopicCreateDTO;
import com.example.forumhub.service.TopicService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/topics")
public class TopicController {
    private final TopicService service;
    public TopicController(TopicService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Topic> create(@Valid @RequestBody TopicCreateDTO dto, Authentication auth) {
        Topic t = service.create(dto, auth);
        return ResponseEntity.created(URI.create("/api/topics/" + t.getId())).body(t);
    }

    @GetMapping
    public ResponseEntity<List<Topic>> all() { return ResponseEntity.ok(service.findAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<Topic> byId(@PathVariable Long id) { return ResponseEntity.ok(service.findById(id)); }

    @PutMapping("/{id}")
    public ResponseEntity<Topic> update(@PathVariable Long id, @Valid @RequestBody TopicCreateDTO dto, Authentication auth) {
        return ResponseEntity.ok(service.update(id, dto, auth));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, Authentication auth) {
        service.delete(id, auth);
        return ResponseEntity.noContent().build();
    }
}
