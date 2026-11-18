package com.engineeringdigest.RestApi.controller;
import com.engineeringdigest.RestApi.dto.PostRequest;
import com.engineeringdigest.RestApi.dto.PostResponse;
import com.engineeringdigest.RestApi.service.PostService;
import document.PostDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @PostMapping("/posts/create")
    public ResponseEntity<PostResponse> createPost(@RequestParam int userId, @RequestBody PostRequest postRequest) {
       PostResponse postResponse = postService.createPost(userId, postRequest);
        return ResponseEntity.ok(postResponse);
    }

    @GetMapping("/posts/{userId}")
    public ResponseEntity<List<PostResponse>> getPostbyUser(@PathVariable int userId) {
        List<PostResponse> postResponses = postService.getPostbyUser(userId);
        return ResponseEntity.ok(postResponses);
    }

     @GetMapping("/search")
    public ResponseEntity<List<PostDocument>> searchPosts(@RequestParam String query) {
        return ResponseEntity.ok(postService.searchPosts(query));
     }

     @GetMapping("/search/tag")
    public ResponseEntity<List<PostDocument>> searchByTag(@RequestParam String tag) {
        return ResponseEntity.ok(postService.searchbyTag(tag));
     }
}
