package com.example.linkedin.Repository;

import com.example.linkedin.Model.Job;
import com.example.linkedin.Model.Post;
import com.example.linkedin.Model.User;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Set;

public interface PostRepository extends CrudRepository<Post, Integer> {
    List<Post> findAllByUserCreatorIn(Set<User> users);
}
