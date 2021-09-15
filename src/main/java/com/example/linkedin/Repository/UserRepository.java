package com.example.linkedin.Repository;

import com.example.linkedin.Model.User;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Integer> {
    boolean existsByUsername(String username);
    Optional<User> findByUsername(String username);
    List<User> findByNameContainingOrSurnameContaining(String query, String query2);
}
