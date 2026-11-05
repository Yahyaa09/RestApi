package com.engineeringdigest.RestApi.service;

import com.engineeringdigest.RestApi.exception.ResourceNotFoundException;
import com.engineeringdigest.RestApi.model.Post;
import com.engineeringdigest.RestApi.model.Tag;
import com.engineeringdigest.RestApi.repository.PostRepository;
import com.engineeringdigest.RestApi.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class TagService {
    private final TagRepository tagRepository;
    private final PostRepository postRepository;

    public void addTagsToPost(int postId,List<Tag> tags) {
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
