package com.example.linkedin.Repository;

import com.example.linkedin.Model.Certification;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface CertificationRepository extends CrudRepository<Certification, Integer> {
    List<Certification> findByUserUserId(Integer userId);
}
