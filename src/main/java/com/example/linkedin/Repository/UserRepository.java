package com.example.linkedin.Repository;

import com.example.linkedin.Model.User;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface UserRepository extends CrudRepository<User, Integer> {
    boolean existsByUsername(String email);
    User findByUsername(String email);
    List<User> findByNameContainingOrSurnameContaining(String query, String query2);
}
