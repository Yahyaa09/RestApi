package com.engineeringdigest.RestApi;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/users")
public class UserController {
    private Map<Integer, User> userStorage = new HashMap<>();
    AtomicInteger id = new AtomicInteger(1);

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
        User user = new User();
        user.setName(request.getName());
        user.setAge(request.getAge());
        int id = this.id.getAndIncrement();
        user.setId(id);
        userStorage.put(id,user);

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setAge(user.getAge());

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
        if(user.getName()!= null && user.getName()!= "")
        {
            userStorage.get(id).setName(user.getName());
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
