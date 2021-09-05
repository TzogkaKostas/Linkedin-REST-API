package com.example.linkedin.Repository;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Education;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface EducationRepository extends CrudRepository<Education, Integer> {
    List<Education> findByUserUserId(Integer userId);
}