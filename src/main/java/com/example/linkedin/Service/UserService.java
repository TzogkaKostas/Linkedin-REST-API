package com.example.linkedin.Service;

import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    int saveUser(User user);

    int saveEducation(Education education);
}