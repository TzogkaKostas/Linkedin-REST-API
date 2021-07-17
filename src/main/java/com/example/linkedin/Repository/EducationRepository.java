package com.example.linkedin.Repository;

import com.example.linkedin.Model.Education;
import org.springframework.data.repository.CrudRepository;

public interface EducationRepository extends CrudRepository<Education, Integer> {
}