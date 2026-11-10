package com.engineeringdigest.RestApi.controller;

import com.engineeringdigest.RestApi.dto.UserPatchRequest;
import com.engineeringdigest.RestApi.dto.UserListResponse;
import com.engineeringdigest.RestApi.dto.UserRequest;
import com.engineeringdigest.RestApi.dto.UserResponse;
import com.engineeringdigest.RestApi.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(name = "User API", description = "API for managing users")
@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/users")
    @Operation(summary = "Get all users", description = "Retrieve a list of all users")
    public ResponseEntity<UserListResponse> getUsers()
    {
        UserListResponse allUsers = userService.getAllUsers();
        return ResponseEntity.ok(allUsers);
    }

    @GetMapping("/user/{id}")
    @Operation(summary = "Get user by ID", description = "Retrieve a user by their ID")
    public ResponseEntity<UserResponse> getUserById(@PathVariable int id)
    {
        UserResponse userResponse = userService.getUser(id);
        return ResponseEntity.ok(userResponse);
    }

    @PostMapping("/user")
    @Operation(summary = "Create user", description = "Create a new user")
    public ResponseEntity<UserResponse> createUser(@RequestBody @Valid UserRequest request)
    {
        UserResponse userResponse = userService.createUser(request);
        return ResponseEntity.status(201).body(userResponse);
    }

    @PutMapping("/user/{id}")
    @Operation(summary = "Replace user", description = "Replace an existing user with a new one")
    public ResponseEntity<UserResponse> replaceUser(@PathVariable int id, @RequestBody @Valid UserRequest userRequest)
    {
        UserResponse userResponse = userService.replaceUser(id, userRequest);
        return ResponseEntity.ok(userResponse);
    }

    @PatchMapping("/user/{id}")
    @Operation(summary = "Update user", description = "Update an existing user")
    public ResponseEntity<UserResponse> updateUser(@PathVariable int id, @RequestBody @Valid UserPatchRequest userPatchRequest)
    {
        UserResponse userResponse = userService.updateUser(id, userPatchRequest);
        return ResponseEntity.ok(userResponse);
    }

    @DeleteMapping("/user/{id}")
    @Operation(summary = "Delete user", description = "Delete a user by their ID")
    public ResponseEntity<Void> deleteUser(@PathVariable int id)
    {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/users/search")
    @Operation(summary = "Search users", description = "Search for users by name and age")
    public ResponseEntity<List<UserResponse>> searchUsers(@RequestParam String name, @RequestParam int age) {
        return ResponseEntity.ok(userService.searchUsers(name, age));
    }
}
