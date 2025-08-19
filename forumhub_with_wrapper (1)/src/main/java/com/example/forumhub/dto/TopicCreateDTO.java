package com.example.forumhub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TopicCreateDTO(
    @NotBlank @Size(min=3, max=150) String title,
    @NotBlank @Size(min=5, max=4000) String message
) {}
