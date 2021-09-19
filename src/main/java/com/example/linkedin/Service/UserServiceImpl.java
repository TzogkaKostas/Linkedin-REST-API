package com.example.linkedin.Service;

import com.example.linkedin.MapStruct.DTO.*;
import com.example.linkedin.MapStruct.Mapper.MapStructMapper;
import com.example.linkedin.Model.*;
import com.example.linkedin.Repository.*;
import com.example.linkedin.Security.UserDetailsServiceImpl;
import com.sun.org.apache.xpath.internal.operations.Mult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.EntityManager;
import javax.swing.text.html.Option;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    public static final String IMAGES_DIR = "src/main/resources/images/";

    private final UserRepository userRepository;
    private final EducationRepository educationRepository;
    private final ExperienceRepository experienceRepository;
    private final CertificationRepository certificationRepository;
    private final MultimediaRepository multimediaRepository;
    private final UserDetailsServiceImpl userDetailsService;
    private final EntityManager entityManager;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, EducationRepository educationRepository,
                           ExperienceRepository experienceRepository, CertificationRepository certificationRepository,
                           MultimediaRepository multimediaRepository, UserDetailsServiceImpl userDetailsService,
                           EntityManager entityManager) {
        this.userRepository = userRepository;
        this.educationRepository = educationRepository;
        this.experienceRepository = experienceRepository;
        this.certificationRepository = certificationRepository;
        this.multimediaRepository = multimediaRepository;
        this.userDetailsService = userDetailsService;
        this.entityManager = entityManager;
    }

    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    public int saveUser(UserDto userDto) {
        User user = MapStructMapper.INSTANCE.userDtoToUser(userDto);

        if (userRepository.existsByUsername(user.getUsername()))
            return -1;

        user.setPassword(passwordEncoder().encode(user.getPassword()));
        userRepository.save(user);

        return 1;
    }

    public List<EducationDto> getEducations(Integer userId) {
        List<Education> educations = educationRepository.findByUserUserId(userId);

        if (educations.isEmpty())
            return Collections.emptyList();

        return MapStructMapper.INSTANCE.educationsToEducationsDto(educations);
    }

    public List<ExperienceDto> getExperiences(Integer userId) {
        List<Experience> experiences = experienceRepository.findByUserUserId(userId);

        if (experiences.isEmpty())
            return Collections.emptyList();

        return MapStructMapper.INSTANCE.experiencesToExperiencesDto(experiences);
    }

    public List<CertificationDto> getCertifications(Integer userId) {
        List<Certification> certifications = certificationRepository.findByUserUserId(userId);

        if (certifications.isEmpty())
            return Collections.emptyList();

        return MapStructMapper.INSTANCE.certificationsToCertificationsDto(certifications);
    }

    public int saveEducation(EducationDto educationDto) {
        Education education = MapStructMapper.INSTANCE.educationDtoToEducation(educationDto);
        User user = entityManager.getReference(User.class, educationDto.getUserId());
        education.setUser(user);

        educationRepository.save(education);

        return 1;
    }

    public int saveExperience(ExperienceDto experienceDto) {
        Experience experience = MapStructMapper.INSTANCE.experienceDtoToExperience(experienceDto);
        User user = entityManager.getReference(User.class, experienceDto.getUserId());
        experience.setUser(user);

        experienceRepository.save(experience);

        return 1;
    }

    public int saveCertification(CertificationDto certificationDto) {
        Certification certification = MapStructMapper.INSTANCE.certificationDtoToCertification(certificationDto);
        User user = entityManager.getReference(User.class, certificationDto.getUserId());
        certification.setUser(user);

        certificationRepository.save(certification);

        return 1;
    }

    public int updateEducation(EducationDto educationDto)  {
        Optional<Education> education = educationRepository.findById(educationDto.getEducationId());

        if (!education.isPresent())
            return -1;

        MapStructMapper.INSTANCE.updateFromEducationDto(educationDto, education.get());

        educationRepository.save(education.get());

        return 1;
    }

    public int updateExperience(ExperienceDto experienceDto)  {
        Optional<Experience> experience = experienceRepository.findById(experienceDto.getExperienceId());

        if (!experience.isPresent())
            return -1;

        MapStructMapper.INSTANCE.updateFromExperienceDto(experienceDto, experience.get());

        experienceRepository.save(experience.get());

        return 1;
    }

    public int updateCertification(CertificationDto certificationDto) {
        Optional<Certification> certification = certificationRepository.findById(certificationDto.getCertificationId());

        if (!certification.isPresent())
            return -1;

        MapStructMapper.INSTANCE.updateFromCertificationDto(certificationDto, certification.get());

        certificationRepository.save(certification.get());

        return 1;
    }

    public int deleteEducation(Integer educationId)  {
        Optional<Education> education = educationRepository.findById(educationId);

        if (!education.isPresent())
            return -1;

        educationRepository.deleteById(educationId);

        return 1;
    }

    public int deleteExperience(Integer experienceId)  {
        Optional<Experience> experience = experienceRepository.findById(experienceId);

        if (!experience.isPresent())
            return -1;

        experienceRepository.deleteById(experienceId);

        return 1;
    }

    public int deleteCertification(Integer certificationId) {
        Optional<Certification> certification = certificationRepository.findById(certificationId);

        if (!certification.isPresent())
            return -1;

        certificationRepository.deleteById(certificationId);

        return 1;
    }

    public Optional<UserDto> getUser(Integer userId) {
        Optional<User> user = userRepository.findById(userId);

        if (!user.isPresent())
            return Optional.empty();

        UserDto userDto = MapStructMapper.INSTANCE.userToUserDto(user.get());

        return Optional.of(userDto);
    }

    public Optional<UserDto> getUser(String username, String password) {
        Optional<User> user = userRepository.findByUsername(username);

        if (!user.isPresent())
            return Optional.empty();

        if (!passwordEncoder().matches(password, user.get().getPassword()))
            return Optional.empty();

        UserDto userDto = MapStructMapper.INSTANCE.userToUserDto(user.get());
        return Optional.of(userDto);
    }

    public int updateUser(UserDto userDto) {
        Optional<User> user = userRepository.findById(userDto.getUserId());

        if (!user.isPresent())
            return -1;

        if (userDto.getPassword() != null)
            userDto.setPassword(passwordEncoder().encode(userDto.getPassword()));

            MapStructMapper.INSTANCE.updateFromUserDto(userDto, user.get());

        userRepository.save(user.get());

        return 1;
    }

    public Integer saveUserImage(Integer userId, MultipartFile file) throws IOException {
        Optional<User> user = userRepository.findById(userId);
        if (!user.isPresent())
            return -1;

        Multimedia multimedia = saveImage(file);

        user.get().setMultimedia(multimedia);

        userRepository.save(user.get());

        return 1;
    }

    public Multimedia saveImage(MultipartFile file) throws IOException {
        Multimedia multimedia = multimediaRepository.save(new Multimedia());

        String fileName = "image" + multimedia.getMultimediaId() + ".jpg";
        Path filePath = Paths.get(IMAGES_DIR, fileName);
        file.transferTo(filePath);

        multimedia.setMultimediaPath(fileName);

        return multimediaRepository.save(multimedia);
    }

    public byte[] getUserImage(Integer userId) throws IOException {
        Optional<User> user = userRepository.findById(userId);

        if (!user.isPresent())
            return null;

        if (user.get().getMultimedia() == null )
            return null;

            Optional<Multimedia> multimedia = multimediaRepository.findById(user.get().getMultimedia().getMultimediaId());

        if (!multimedia.isPresent())
            return null;

        File file = new File(IMAGES_DIR + multimedia.get().getMultimediaPath());

        return Files.readAllBytes(file.toPath());
    }

    public String getMultimedia(Integer multimediaId) {
        Optional<Multimedia> multimedia = multimediaRepository.findById(multimediaId);

        if (!multimedia.isPresent())
            return "";

        return IMAGES_DIR + multimedia.get().getMultimediaPath();
    }






    public Optional<CertificationDto> getCertification(Integer id) {
        Optional<Certification> certification = certificationRepository.findById(id);

        if (!certification.isPresent())
            return Optional.empty();

        CertificationDto certificationDto = MapStructMapper.INSTANCE.certificationToCertificationDto(certification.get());

        return Optional.of(certificationDto);
    }

    public Optional<EducationDto> getEducation(Integer id) {
        Optional<Education> education = educationRepository.findById(id);
        if (!education.isPresent())
            return Optional.empty();

        EducationDto educationDto = MapStructMapper.INSTANCE.educationToEducationDto(education.get());

        return Optional.of(educationDto);
    }

}