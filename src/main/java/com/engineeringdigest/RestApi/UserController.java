package com.engineeringdigest.RestApi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/users")
public class UserController {
    private Map<Integer, User> userStorage = new HashMap<>();
    AtomicInteger id = new AtomicInteger(1);
    @Autowired
    private UserMapper userMapper;

    @GetMapping
    public List<User> getUsers()
    {
        return new ArrayList<>(userStorage.values());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable int id)
    {
        if(!userStorage.keySet().contains(id)){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userStorage.get(id));
    }

    @PostMapping
    private UserResponse createUser(@RequestBody UserRequest request)
    {
        User user = userMapper.toUser(request);
        int id = this.id.getAndIncrement();
        user.setId(id);
        userStorage.put(id,user);

        UserResponse response = userMapper.toUserResponse(user);

        return response;
    }

    @PutMapping("/user/{id}")
    public User replaceUser(@PathVariable int id, @RequestBody User user)
    {
        user.setId(id);
        userStorage.put(id,user);
        return userStorage.get(id);
    }

    @PatchMapping("/user/{id}")
    public User updateUser(@PathVariable int id, @RequestBody User user)
    {
        if(user.getAge() > 0)
        {
            userStorage.get(id).setAge(user.getAge());
        }
        if(user.getFullname()!= null && user.getFullname()!= "")
        {
            userStorage.get(id).setFullname(user.getFullname());
        }
        return userStorage.get(id);
    }

    @DeleteMapping("/user/{id0}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id)
    {
        User removeUser = userStorage.remove(id);
        return ResponseEntity.noContent().build();
    }


}
