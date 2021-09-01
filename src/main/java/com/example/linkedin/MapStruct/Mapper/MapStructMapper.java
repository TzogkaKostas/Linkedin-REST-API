package com.example.linkedin.MapStruct.Mapper;

import com.example.linkedin.MapStruct.DTO.CertificationDto;
import com.example.linkedin.MapStruct.DTO.EducationDto;
import com.example.linkedin.MapStruct.DTO.ExperienceDto;
import com.example.linkedin.MapStruct.DTO.UserDto;
import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.Model.User;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MapStructMapper {
    MapStructMapper INSTANCE = Mappers.getMapper( MapStructMapper.class );

    User userDtoToUser(UserDto userDto);

    Education educationDtoToEducation(EducationDto educationDto);
    EducationDto educationToEducationDto(Education education);
    List<EducationDto> educationsToEducationsDto(List<Education> certifications);
    void updateFromEducationDto(EducationDto educationDto, @MappingTarget Education education);

    Experience experienceDtoToExperience(ExperienceDto experienceDto);
    List<ExperienceDto> experiencesToExperiencesDto(List<Experience> experiences);
    void updateFromExperienceDto(ExperienceDto experienceDto, @MappingTarget Experience experience);

    Certification certificationDtoToCertification(CertificationDto certificationDto);
    CertificationDto certificationToCertificationDto(Certification certification);
    List<CertificationDto> certificationsToCertificationsDto(List<Certification> certifications);
    void updateFromCertificationDto(CertificationDto certificationDto, @MappingTarget Certification certification);
}
