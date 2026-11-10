package com.engineeringdigest.RestApi.service;

import com.engineeringdigest.RestApi.dto.UserListResponse;
import com.engineeringdigest.RestApi.dto.UserPatchRequest;
import com.engineeringdigest.RestApi.dto.UserRequest;
import com.engineeringdigest.RestApi.dto.UserResponse;
import com.engineeringdigest.RestApi.mapper.GlobalMapper;
import com.engineeringdigest.RestApi.model.User;
import com.engineeringdigest.RestApi.repository.UserRepository;
import com.engineeringdigest.RestApi.utils.UserUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final GlobalMapper globalMapper;
    private final UserRepository userRepository;

    @Cacheable(cacheNames = "users", key = "'all' ")
    public UserListResponse getAllUsers() {
        List<UserResponse> users = userRepository.findAll().stream()
                .map(globalMapper::toUserResponse)
                .toList();
        log.info("Retrieved {} users", users.size());
        return new UserListResponse(users);
    }

    @Cacheable(cacheNames = "user", key = "#id")
    public UserResponse getUser(int id) {
        User user = UserUtils.getUserOrThrow(userRepository, id);
        log.info("Retrieved user with id {}", id);
        return globalMapper.toUserResponse(user);
    }

    @CacheEvict(cacheNames = "users", allEntries = true)
    public UserResponse createUser(UserRequest request) {
        User user = globalMapper.toUser(request);
        user = userRepository.save(user);
        log.info("Created user with id {}", user.getId());
        return globalMapper.toUserResponse(user);
    }

    @Caching(
            evict = {
                @CacheEvict(cacheNames = "users", allEntries = true)
            },
            put = {
                @CachePut(cacheNames = "user", key = "#id")
            })
    public UserResponse replaceUser(int id, UserRequest userRequest) {
        User user = UserUtils.getUserOrThrow(userRepository, id);
        User replacement = globalMapper.toUser(userRequest);
        user.setFullname(replacement.getFullname());
        user.setAge(replacement.getAge());
        user = userRepository.save(user);
        log.info("Replaced user with id {}", id);
        return globalMapper.toUserResponse(user);
    }

    @Caching(
            evict = {
                @CacheEvict(cacheNames = "users", allEntries = true)
            },
            put = {
                @CachePut(cacheNames = "user", key = "#id")
            })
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

    @Caching(
            evict = {
                @CacheEvict(cacheNames = "users", allEntries = true),
                @CacheEvict(cacheNames = "user", key = "#id")
            })
    public void deleteUser(int id) {
        User user = UserUtils.getUserOrThrow(userRepository, id);
        userRepository.delete(user);
        log.info("Deleted user with id {}", id);
    }

    public List<UserResponse> searchUsers(String name, int age) {
        List<UserResponse> users = userRepository.findByFullnameContainingIgnoreCaseAndAgeGreaterThanEqual(name, age)
                .stream()
                .map(globalMapper::toUserResponse)
                .toList();
        log.info("User search returned {} results", users.size());
        return users;
    }
}
