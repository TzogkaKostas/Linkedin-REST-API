package com.example.linkedin.Controller;

import com.example.linkedin.MapStruct.DTO.CertificationDto;
import com.example.linkedin.MapStruct.DTO.EducationDto;
import com.example.linkedin.MapStruct.DTO.ExperienceDto;
import com.example.linkedin.MapStruct.DTO.UserDto;
import com.example.linkedin.Service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController()
@CrossOrigin
@RequestMapping(value = "user")
public class UserController {

    private final UserServiceImpl userServiceImpl;

    @Autowired
    public UserController(UserServiceImpl userServiceImpl) {
        this.userServiceImpl = userServiceImpl;
    }

    @PostMapping(value = "/sign-up")
    public ResponseEntity<String> signUp(@RequestBody UserDto userDto) {
        if (userServiceImpl.saveUser(userDto) == -1)
            return new ResponseEntity<>("username already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/{id}/educations")
    public List<EducationDto> getEducations(@PathVariable Integer id) {
        return userServiceImpl.getEducations(id);
    }

    @GetMapping(value = "/{id}/experiences")
    public List<ExperienceDto> getExperiences(@PathVariable Integer id) {

        return userServiceImpl.getExperiences(id);
    }

    @GetMapping(value = "/{id}/certifications")
    public List<CertificationDto> getCertifications(@PathVariable Integer id) {
        return userServiceImpl.getCertifications(id);
    }

    @PostMapping(value = "/education")
    public ResponseEntity<String> createEducation(@RequestBody EducationDto educationDto) {
        if (educationDto.getUserId() == null)
            return new ResponseEntity<>("User id is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.saveEducation(educationDto) != 1)
            return new ResponseEntity<>("education already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @PostMapping(value = "/experience")
    public ResponseEntity<String> saveExperience(@RequestBody ExperienceDto experienceDto) {
        if (experienceDto.getUserId() == null)
            return new ResponseEntity<>("User id is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.saveExperience(experienceDto) != 1)
            return new ResponseEntity<>("experience already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @PostMapping(value = "/certification")
    public ResponseEntity<String> saveCertification(@RequestBody CertificationDto certificationDto) {
        if (certificationDto.getUserId() == null)
            return new ResponseEntity<>("User id is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.saveCertification(certificationDto) != 1)
            return new ResponseEntity<>("certification already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @PatchMapping(value = "/education")
    public ResponseEntity<String> updateEducation(@RequestBody EducationDto educationDto) {
        if (educationDto.getEducationId() == null)
            return new ResponseEntity<>("education id is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.updateEducation(educationDto) != 1)
            return new ResponseEntity<>("experience not found", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @PatchMapping(value = "/experience")
    public ResponseEntity<String> updateExperience(@RequestBody ExperienceDto experienceDto) {
        if (experienceDto.getExperienceId() == null)
            return new ResponseEntity<>("experience id is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.updateExperience(experienceDto) != 1)
            return new ResponseEntity<>("experience not found", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @PatchMapping(value = "/certification")
    public ResponseEntity<String> updateCertification(@RequestBody CertificationDto certificationDto) {
        if (certificationDto.getCertificationId() == null)
            return new ResponseEntity<>("Certification id is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.updateCertification(certificationDto) != 1)
            return new ResponseEntity<>("certification not found", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }






    @GetMapping(value = "/certification_test")
    public Optional<CertificationDto> getCertification_test() {
        return userServiceImpl.getCertification(3);
    }

    @GetMapping(value = "/certification/{id}")
    public Optional<CertificationDto> getCertification(@PathVariable Integer id) {
        return userServiceImpl.getCertification(id);
    }

    @GetMapping(value = "/education/{id}")
    public Optional<EducationDto> getEducation(@PathVariable Integer id)
    {
        return userServiceImpl.getEducation(id);
    }

}
