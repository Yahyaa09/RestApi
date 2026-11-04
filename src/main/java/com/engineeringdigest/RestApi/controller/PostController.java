package com.engineeringdigest.RestApi.controller;

import com.engineeringdigest.RestApi.dto.PostRequest;
import com.engineeringdigest.RestApi.dto.PostResponse;
import com.engineeringdigest.RestApi.exception.ResourceNotFoundException;
import com.engineeringdigest.RestApi.mapper.GlobalMapper;
import com.engineeringdigest.RestApi.model.Post;
import com.engineeringdigest.RestApi.model.User;
import com.engineeringdigest.RestApi.repository.PostRepository;
import com.engineeringdigest.RestApi.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PostController {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final GlobalMapper globalMapper;

    public PostController(PostRepository postRepository, UserRepository userRepository, GlobalMapper globalMapper) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.globalMapper = globalMapper;
    }

    @PostMapping("/posts/create")
    public PostResponse createPost(@RequestParam int userId, @RequestBody PostRequest postRequest) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Post post = globalMapper.toPost(postRequest);
        post.setUser(user);
        return globalMapper.toPostResponse(postRepository.save(post));
    }

    @GetMapping("/posts/{userid}")
    public List<PostResponse> getPostbyUser(@PathVariable int userid) {
        if (!userRepository.existsById(userid)) {
            throw new ResourceNotFoundException("User not found");
        }
        return postRepository.findByUserId(userid).stream()
                .map(globalMapper::toPostResponse)
                .toList();
    }
}
