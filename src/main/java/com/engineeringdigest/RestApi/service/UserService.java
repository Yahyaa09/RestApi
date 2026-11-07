package com.engineeringdigest.RestApi.service;

import com.engineeringdigest.RestApi.dto.UserPatchRequest;
import com.engineeringdigest.RestApi.dto.UserRequest;
import com.engineeringdigest.RestApi.dto.UserResponse;
import com.engineeringdigest.RestApi.mapper.GlobalMapper;
import com.engineeringdigest.RestApi.model.User;
import com.engineeringdigest.RestApi.repository.UserRepository;
import com.engineeringdigest.RestApi.utils.UserUtils;

import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
  private final GlobalMapper globalMapper;
  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public List<UserResponse> getAllUsers() {
    List<UserResponse> users =
        userRepository.findAll().stream().map(globalMapper::toUserResponse).toList();
    log.info("Retrieved {} users", users.size());
    return users;
  }

  public UserResponse getUser(int id) throws AccessDeniedException {

      Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
      User loggedInUser = (User) authentication.getPrincipal();
      if(loggedInUser.getId() != id  && !loggedInUser.getRole().equals("ADMIN")) {
          log.warn("User {} tried to access data of User {}", loggedInUser.getUsername(), id);
          throw new AccessDeniedException("Access denied");
      }
    User user = UserUtils.getUserOrThrow(userRepository, id);
    log.info("Retrieved user with id {}", id);
    return globalMapper.toUserResponse(user);
  }

  public UserResponse createUser(UserRequest request) {
    User user = globalMapper.toUser(request);
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    user.setRole("USER"); // DEFAULTED IN DATABASE TOO
    user = userRepository.save(user);
    log.info("Created user with id {}", user.getId());
    return globalMapper.toUserResponse(user);
  }

  public UserResponse replaceUser(int id, UserRequest userRequest) {
    User user = UserUtils.getUserOrThrow(userRepository, id);
    User replacement = globalMapper.toUser(userRequest);
    user.setFullname(replacement.getFullname());
    user.setAge(replacement.getAge());
    user = userRepository.save(user);
    log.info("Replaced user with id {}", id);
    return globalMapper.toUserResponse(user);
  }

  public UserResponse updateUser(int id, UserPatchRequest userPatchRequest) {
    User user = UserUtils.getUserOrThrow(userRepository, id);
    User updates = globalMapper.toUser(userPatchRequest);

    if (userPatchRequest.getName() != null) {
      user.setFullname(updates.getFullname());
    }
    if (userPatchRequest.getAge() != null) {
      user.setAge(updates.getAge());
    }

    user = userRepository.save(user);
    log.info("Updated user with id {}", id);
    return globalMapper.toUserResponse(user);
  }

  public void deleteUser(int id) {
    User user = UserUtils.getUserOrThrow(userRepository, id);
    userRepository.delete(user);
    log.info("Deleted user with id {}", id);
  }

  public List<UserResponse> searchUsers(String name, int age) {
    List<UserResponse> users =
        userRepository.findByFullnameContainingIgnoreCaseAndAgeGreaterThanEqual(name, age).stream()
            .map(globalMapper::toUserResponse)
            .toList();
    log.info("User search returned {} results", users.size());
    return users;
  }
}
