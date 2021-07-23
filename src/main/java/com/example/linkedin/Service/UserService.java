package com.example.linkedin.Service;

import com.example.linkedin.MapStruct.DTO.CertificationDto;
import com.example.linkedin.MapStruct.DTO.EducationDto;
import com.example.linkedin.MapStruct.DTO.ExperienceDto;
import com.example.linkedin.MapStruct.DTO.UserDto;
import com.example.linkedin.Model.Education;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    int saveUser(UserDto userDto);

    int saveCertification(CertificationDto certificationDto);
    int saveExperience(ExperienceDto experienceDto);
    int saveEducation(EducationDto educationDto);
}