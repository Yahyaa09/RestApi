package com.engineeringdigest.RestApi.utils;

import com.engineeringdigest.RestApi.exception.ResourceNotFoundException;
import com.engineeringdigest.RestApi.model.User;
import com.engineeringdigest.RestApi.repository.UserRepository;

public final class UserUtils {
    private UserUtils() {
    }

    public static User getUserOrThrow(UserRepository userRepository, int id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User with id " + id + " not found"));
    }
}
