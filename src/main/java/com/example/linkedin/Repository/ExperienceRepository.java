package com.example.linkedin.Repository;

import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ExperienceRepository extends CrudRepository<Experience, Integer> {
    List<Experience> findByUserUserId(Integer userId);
}