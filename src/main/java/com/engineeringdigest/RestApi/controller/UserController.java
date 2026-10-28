package com.engineeringdigest.RestApi.controller;

import com.engineeringdigest.RestApi.dto.UserPatchRequest;
import com.engineeringdigest.RestApi.dto.UserRequest;
import com.engineeringdigest.RestApi.dto.UserResponse;
import com.engineeringdigest.RestApi.mapper.UserMapper;
import com.engineeringdigest.RestApi.model.User;
import com.engineeringdigest.RestApi.repository.UserRepository;
import com.engineeringdigest.RestApi.utils.UserUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Tag(name = "User API", description = "API for managing users")
@RestController
public class UserController {
    private final UserMapper userMapper;
    private final UserRepository userRepository;

    public UserController(UserMapper userMapper, UserRepository userRepository) {
        this.userMapper = userMapper;
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    @Operation(summary = "Get all users", description = "Retrieve a list of all users")
    public List<UserResponse> getUsers()
    {
        return userRepository.findAll().stream()
                .map(userMapper::toUserResponse)
                .toList();
    }

    @GetMapping("/user/{id}")
    @Operation(summary = "Get user by ID", description = "Retrieve a user by their ID")
    public ResponseEntity<UserResponse> getUser(@PathVariable int id)
    {
        User user = UserUtils.getUserOrThrow(userRepository, id);
        return ResponseEntity.ok(userMapper.toUserResponse(user));
    }

    @PostMapping("/user")
    @Operation(summary = "Create user", description = "Create a new user")
    public UserResponse createUser(@RequestBody @Valid UserRequest request)
    {
        User user = userMapper.toUser(request);
        user = userRepository.save(user);
        return userMapper.toUserResponse(user);
    }

    @PutMapping("/user/{id}")
    @Operation(summary = "Replace user", description = "Replace an existing user with a new one")
    public UserResponse replaceUser(@PathVariable int id, @RequestBody @Valid UserRequest userRequest)
    {
        UserUtils.getUserOrThrow(userRepository, id);
        User user = userMapper.toUser(userRequest);
        user.setId(id);
        userRepository.update(user);
        return userMapper.toUserResponse(user);
    }

    @PatchMapping("/user/{id}")
    @Operation(summary = "Update user", description = "Update an existing user")
    public UserResponse updateUser(@PathVariable int id, @RequestBody @Valid UserPatchRequest userPatchRequest)
    {

        User existingUser = UserUtils.getUserOrThrow(userRepository, id);
        User newUser = userMapper.toUser(userPatchRequest);

        if(newUser.getFullname() != null) {
            existingUser.setFullname(newUser.getFullname());
        }
        if(newUser.getAge() != 0) {
            existingUser.setAge(newUser.getAge());
        }
        userRepository.update(existingUser);
        return userMapper.toUserResponse(existingUser);
    }

    @DeleteMapping("/user/{id}")
    @Operation(summary = "Delete user", description = "Delete a user by their ID")
      public ResponseEntity<Void> deleteUser(@PathVariable int id)
      {
          UserUtils.getUserOrThrow(userRepository, id);
          userRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
