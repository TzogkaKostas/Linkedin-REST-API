package com.example.linkedin.Repository;

import com.example.linkedin.Model.Job;
import com.example.linkedin.Model.User;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Set;

public interface JobRepository extends CrudRepository<Job, Integer> {
    List<Job> findAllByUserCreatorIn(Set<User> users);
    List<Job> findAllByUserCreator(User user);
    List<Job> findAll();

}
