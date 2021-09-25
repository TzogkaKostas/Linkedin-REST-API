package com.example.linkedin.Repository;

import com.example.linkedin.Model.Chat;
import com.example.linkedin.Model.Comment;
import com.example.linkedin.Model.Post;
import com.example.linkedin.Model.User;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface CommentRepository extends CrudRepository<Comment, Integer> {
    List<Comment> findAllByPost(Post post);
}
