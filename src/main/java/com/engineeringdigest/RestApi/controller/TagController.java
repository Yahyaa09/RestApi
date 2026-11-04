package com.engineeringdigest.RestApi.controller;

import com.engineeringdigest.RestApi.exception.ResourceNotFoundException;
import com.engineeringdigest.RestApi.model.Post;
import com.engineeringdigest.RestApi.model.Tag;
import com.engineeringdigest.RestApi.repository.PostRepository;
import com.engineeringdigest.RestApi.repository.TagRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TagController {

    private TagRepository tagRepository;
    private PostRepository postRepository;

    public TagController(TagRepository tagRepository, PostRepository postRepository) {
        this.tagRepository = tagRepository;
        this.postRepository = postRepository;
    }

    @PostMapping("/tags/create/{postId}")
    public void addTagsToPost(@PathVariable int postId, @RequestBody List<Tag> tags) {
        Post post = postRepository.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post not found"));

        for (Tag tag : tags) {
            Tag existingTag = tagRepository.findByName(tag.getName());
            if (existingTag != null) {
                post.getTags().add(existingTag);
            } else {
                Tag savedTag = tagRepository.save(tag);
                post.getTags().add(savedTag);
            }
        }

        postRepository.save(post);
    }
}
