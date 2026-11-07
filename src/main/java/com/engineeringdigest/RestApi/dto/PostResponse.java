package com.engineeringdigest.RestApi.dto;

import com.engineeringdigest.RestApi.model.Tag;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Data
public class PostResponse {
  private int id;
  private String title;
  private String context;
  private LocalDateTime createdAt;
  private List<Tag> tags;
}
