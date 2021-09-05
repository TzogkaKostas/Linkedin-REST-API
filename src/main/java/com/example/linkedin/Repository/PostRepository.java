package com.example.linkedin.Repository;

import com.example.linkedin.Model.Post;
import org.springframework.data.repository.CrudRepository;

public interface PostRepository extends CrudRepository<Post, Integer> {
}
