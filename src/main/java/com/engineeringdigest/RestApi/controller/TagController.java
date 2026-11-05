package com.engineeringdigest.RestApi.controller;
import com.engineeringdigest.RestApi.model.Tag;
import com.engineeringdigest.RestApi.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TagController {
    private final TagService tagService;

    @PostMapping("/tags/create/{postId}")
    public ResponseEntity<Void> addTagsToPost(@PathVariable int postId, @RequestBody List<Tag> tags) {
        tagService.addTagsToPost(postId, tags);
        return ResponseEntity.ok().build();
    }
}
