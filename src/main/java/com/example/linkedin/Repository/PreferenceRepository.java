package com.example.linkedin.Repository;

import com.example.linkedin.Model.Job;
import com.example.linkedin.Model.Preference;
import com.example.linkedin.Model.User;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface PreferenceRepository extends CrudRepository<Preference, Integer> {
    Optional<Preference> findByUserAndJob(User user, Job job);
}