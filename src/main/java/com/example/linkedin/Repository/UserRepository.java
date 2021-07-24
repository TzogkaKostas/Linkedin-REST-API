package com.example.linkedin.Repository;

import com.example.linkedin.Model.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, String> {
    boolean existsByUsername(String email);
    User findByUsername(String email);
}
