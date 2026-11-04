package com.engineeringdigest.RestApi.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostRequest {
    @NotNull(message = "title is required")
    private String title;
    @NotNull(message = "context is required")
    private String context;
    private LocalDateTime createdAt;
}
