package com.engineeringdigest.RestApi.dto;

import com.engineeringdigest.RestApi.model.Tag;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class PostResponse {
    private int id;
    private String title;
    private String context;
    private LocalDateTime createdAt;
    private List<Tag> tags;
}
