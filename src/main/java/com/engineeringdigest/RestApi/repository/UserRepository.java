package com.engineeringdigest.RestApi.repository;

import com.engineeringdigest.RestApi.model.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
  // we dont need to learn SQL for this, we can use the built in methods of JpaRepository to do CRUD
  // operations
  // custom methods

  List<User> findByFullnameContainingIgnoreCaseAndAgeGreaterThanEqual(String name, int age);

  // SELECT * FROM users WHERE name LIKE %name% AND age >= age ( GENERATED SQL QUERY)

  Optional<User> findByFullname(String fullname);
}
