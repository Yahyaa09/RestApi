package com.engineeringdigest.RestApi.repository;

import com.engineeringdigest.RestApi.model.Post;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {
  List<Post> findByUserId(int userId);
}
