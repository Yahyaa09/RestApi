package com.engineeringdigest.RestApi.service;

import com.engineeringdigest.RestApi.dto.UserPatchRequest;
import com.engineeringdigest.RestApi.dto.UserRequest;
import com.engineeringdigest.RestApi.dto.UserResponse;
import com.engineeringdigest.RestApi.mapper.GlobalMapper;
import com.engineeringdigest.RestApi.model.User;
import com.engineeringdigest.RestApi.repository.UserRepository;
import com.engineeringdigest.RestApi.utils.UserUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final GlobalMapper globalMapper;
    private final UserRepository userRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public List<UserResponse> getAllUsers() {
        List<UserResponse> users = userRepository.findAll().stream()
                .map(globalMapper::toUserResponse)
                .toList();
        log.info("Retrieved {} users", users.size());
        return users;
    }

    public UserResponse getUser(int id) {
        User user = UserUtils.getUserOrThrow(userRepository, id);
        log.info("Retrieved user with id {}", id);
        return globalMapper.toUserResponse(user);
    }

    public UserResponse createUser(UserRequest request) {
        User user = globalMapper.toUser(request);
        user = userRepository.save(user);
        log.info("Created user with id {}", user.getId());
        UserResponse userResponse = globalMapper.toUserResponse(user);

        String event = " User Created | id : " + userResponse.getId() + "| name " + userResponse.getName();
        kafkaTemplate.send("user-events", String.valueOf(userResponse.getId()), event).whenComplete((res, e) -> {

            if (e == null) {
                log.info("Event published at partition {} at offset {}",
                        res.getRecordMetadata().partition(),
                        res.getRecordMetadata().offset());
            } else {
                log.error("Failed to publish event for userID : {}", userResponse.getId());
            }
        });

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
        List<UserResponse> users = userRepository.findByFullnameContainingIgnoreCaseAndAgeGreaterThanEqual(name, age)
                .stream()
                .map(globalMapper::toUserResponse)
                .toList();
        log.info("User search returned {} results", users.size());
        return users;
    }
}
