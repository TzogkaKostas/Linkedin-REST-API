package com.example.linkedin.Repository;

import com.example.linkedin.MapStruct.DTO.ConnectionUserDto;
import com.example.linkedin.Model.Job;
import com.example.linkedin.Model.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Integer> {
    boolean existsByUsername(String username);
    Optional<User> findByUsername(String username);
    List<User> findByNameContainingOrSurnameContaining(String query, String query2);
    List<User> findAll();

    @Query(value="SELECT u FROM User u WHERE concat(u.name, ' ', u.surname) LIKE %?1%")
    List<User> findUsers(String query);
}
