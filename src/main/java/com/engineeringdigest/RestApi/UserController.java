package com.engineeringdigest.RestApi;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Tag(name = "User API", description = "API for managing users")
@RestController
public class UserController {
    private final Map<Integer, User> userStorage = new HashMap<>();
    private final AtomicInteger userIdSequence = new AtomicInteger(1);
    private final UserMapper userMapper;

    public UserController(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @GetMapping("/users")
    @Operation(summary = "Get all users", description = "Retrieve a list of all users")
    public List<UserResponse> getUsers()
    {
        return userStorage.values().stream().map(userMapper::toUserResponse).toList();
    }

    @GetMapping("/user/{id}")
    @Operation(summary = "Get user by ID", description = "Retrieve a user by their ID")
    public ResponseEntity<UserResponse> getUser(@PathVariable int id)
    {
        if (!userStorage.containsKey(id)) {
            throw new ResourceNotFoundException("User with id " + id + " not found");
        }
        return ResponseEntity.ok(userMapper.toUserResponse(userStorage.get(id)));
    }

    @PostMapping("/user")
    @Operation(summary = "Create user", description = "Create a new user")
    public UserResponse createUser(@RequestBody @Valid UserRequest request)
    {
        User user = userMapper.toUser(request);
        int generatedId = userIdSequence.getAndIncrement();
        user.setId(generatedId);
        userStorage.put(generatedId, user);

        return userMapper.toUserResponse(user);
    }

    @PutMapping("/user/{id}")
    @Operation(summary = "Replace user", description = "Replace an existing user with a new one")
    public UserResponse replaceUser(@PathVariable int id, @RequestBody @Valid UserRequest userRequest)
    {
        if (!userStorage.containsKey(id)) {
            throw new ResourceNotFoundException("User with id " + id + " not found");
        }
        User user = userMapper.toUser(userRequest);
        user.setId(id);
        userStorage.put(id, user);
        return userMapper.toUserResponse(user);
    }

    @PatchMapping("/user/{id}")
    @Operation(summary = "Update user", description = "Update an existing user")
    public UserResponse updateUser(@PathVariable int id, @RequestBody @Valid UserRequest userRequest)
    {
        if (!userStorage.containsKey(id)) {
            throw new ResourceNotFoundException("User with id " + id + " not found");
        }
        User user = userMapper.toUser(userRequest);
        if (user.getAge() > 0) {
            userStorage.get(id).setAge(user.getAge());
        }
        if (user.getFullname() != null && !user.getFullname().isBlank()) {
            userStorage.get(id).setFullname(user.getFullname());
        }
        return userMapper.toUserResponse(userStorage.get(id));
    }

    @DeleteMapping("/user/{id}")
    @Operation(summary = "Delete user", description = "Delete a user by their ID")
      public ResponseEntity<Void> deleteUser(@PathVariable int id)
    {
        if (!userStorage.containsKey(id)) {
            throw new ResourceNotFoundException("User with id " + id + " not found");
        }
        userStorage.remove(id);
        return ResponseEntity.noContent().build();
    }

}
