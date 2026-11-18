package com.engineeringdigest.RestApi.service;
import com.engineeringdigest.RestApi.dto.PostRequest;
import com.engineeringdigest.RestApi.dto.PostResponse;
import com.engineeringdigest.RestApi.exception.ResourceNotFoundException;
import com.engineeringdigest.RestApi.mapper.GlobalMapper;
import com.engineeringdigest.RestApi.model.Post;
import com.engineeringdigest.RestApi.model.Tag;
import com.engineeringdigest.RestApi.model.User;
import com.engineeringdigest.RestApi.repository.PostRepository;
import com.engineeringdigest.RestApi.repository.PostSearchRepository;
import com.engineeringdigest.RestApi.repository.UserRepository;
import document.PostDocument;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final GlobalMapper globalMapper;
    private final PostSearchRepository postSearchRepository;

    public PostResponse createPost(int userId,PostRequest postRequest) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Post post = globalMapper.toPost(postRequest);
        post.setUser(user);
        Post postSaved = postRepository.save(post);
        log.info("Created post with id {}", post.getId());

        PostDocument postDocument = PostDocument.builder()
                .id(postSaved.getId())
                .title(postSaved.getTitle())
                .context(postSaved.getContext())
                .author(postSaved.getUser()!=null ? postSaved.getUser().getFullname() : null)
                .tags(postSaved.getTags()!=null ? postSaved.getTags().stream().map(Tag::getName).toList():null)
                .creationAt(postSaved.getCreatedAt())
                .build();
        postSearchRepository.save(postDocument);
        log.info("Post indexed in Elasticsearch with id {}", postSaved.getId());

        return globalMapper.toPostResponse(postSaved);
    }

    public List<PostDocument> searchPosts(String query) {
        return postSearchRepository.findByTitleOrContext(query, query);
    }

    public List<PostDocument> searchbyTag(String tag) {
        return postSearchRepository.findByTagsContaining(tag);
    }

    public List<PostResponse> getPostbyUser(int userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found");
        }
        log.info("Fetching posts for user with id {}", userId);
        return postRepository.findByUserId(userId).stream()
                .map(globalMapper::toPostResponse)
                .toList();
    }



}
