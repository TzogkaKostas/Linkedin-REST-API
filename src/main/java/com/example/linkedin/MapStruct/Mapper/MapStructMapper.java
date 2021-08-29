package com.example.linkedin.MapStruct.Mapper;

import com.example.linkedin.MapStruct.DTO.CertificationDto;
import com.example.linkedin.MapStruct.DTO.EducationDto;
import com.example.linkedin.MapStruct.DTO.ExperienceDto;
import com.example.linkedin.MapStruct.DTO.UserDto;
import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.Model.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface MapStructMapper {
    MapStructMapper INSTANCE = Mappers.getMapper( MapStructMapper.class );

    Certification certificationDtoToCertification(CertificationDto certificationDto);
    Education educationDtoToEducation(EducationDto educationDto);
    Experience experienceDtoToExperience(ExperienceDto experienceDto);
    User userDtoToUser(UserDto userDto);

    CertificationDto certificationToCertificationDto(Certification certification);
    EducationDto educationToEducationDto(Education education);

}
