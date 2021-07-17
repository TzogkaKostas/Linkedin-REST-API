package com.example.linkedin.Service;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.Model.User;
import com.example.linkedin.Repository.CertificationRepository;
import com.example.linkedin.Repository.EducationRepository;
import com.example.linkedin.Repository.ExperienceRepository;
import com.example.linkedin.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final EducationRepository educationRepository;
    private final ExperienceRepository experienceRepository;
    private final CertificationRepository certificationRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, EducationRepository educationRepository, ExperienceRepository experienceRepository, CertificationRepository certificationRepository) {
        this.userRepository = userRepository;
        this.educationRepository = educationRepository;
        this.experienceRepository = experienceRepository;
        this.certificationRepository = certificationRepository;
    }

    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    public int saveUser(User user) {
        if (userRepository.findById(user.getEmail()).isPresent())
            return -1;

        user.setPassword(passwordEncoder().encode(user.getPassword()));
        userRepository.save(user);

        return 1;
    }

    public int saveEducation(Education education) {

        educationRepository.save(education);

        return 1;
    }

    public int saveExperience(Experience experience) {

        experienceRepository.save(experience);

        return 1;
    }

    public int saveCertification(Certification certification) {

        certificationRepository.save(certification);

        return 1;
    }

}