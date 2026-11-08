package com.engineeringdigest.RestApi.service;

import static com.engineeringdigest.RestApi.utils.AuthUtils.AuthenticateUser;

import com.engineeringdigest.RestApi.dto.PostRequest;
import com.engineeringdigest.RestApi.dto.PostResponse;
import com.engineeringdigest.RestApi.exception.ResourceNotFoundException;
import com.engineeringdigest.RestApi.mapper.GlobalMapper;
import com.engineeringdigest.RestApi.model.Post;
import com.engineeringdigest.RestApi.model.User;
import com.engineeringdigest.RestApi.repository.PostRepository;
import com.engineeringdigest.RestApi.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class PostService {
  private final PostRepository postRepository;
  private final UserRepository userRepository;
  private final GlobalMapper globalMapper;

  public PostResponse createPost(int userId, PostRequest postRequest) {
    AuthenticateUser(userId, "User {} tried to create a new post for User {}");
    User user =
        userRepository
            .findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    Post post = globalMapper.toPost(postRequest);
    post.setUser(user);
    log.info("Created post with id {}", post.getId());
    return globalMapper.toPostResponse(postRepository.save(post));
  }

  public List<PostResponse> getPostbyUser(int userId) {
    AuthenticateUser(userId, "User {} tried to access posts of User {}");
    if (!userRepository.existsById(userId)) {
      throw new ResourceNotFoundException("User not found");
    }
    log.info("Fetching posts for user with id {}", userId);
    return postRepository.findByUserId(userId).stream().map(globalMapper::toPostResponse).toList();
  }
}
