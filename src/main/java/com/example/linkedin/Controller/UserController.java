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

    @PostMapping(value = "/education")
    public ResponseEntity<String> createEducation(@RequestBody EducationDto educationDto) {
        if (userServiceImpl.saveEducation(educationDto) != 1)
            return new ResponseEntity<>("education already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @PostMapping(value = "/experience")
    public ResponseEntity<String> saveExperience(@RequestBody ExperienceDto experienceDto) {
        if (userServiceImpl.saveExperience(experienceDto) != 1)
            return new ResponseEntity<>("experience already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @PostMapping(value = "/certification")
    public ResponseEntity<String> saveCertification(@RequestBody CertificationDto certificationDto) {

        System.out.println(certificationDto);

        if (userServiceImpl.saveCertification(certificationDto) != 1)
            return new ResponseEntity<>("experience already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/certification")
    public Optional<CertificationDto> getCertification() {
        return userServiceImpl.getCertification(3);
    }

    @GetMapping(value = "/education")
    public Optional<EducationDto> getEducation() {
        return userServiceImpl.getEducation(1);
    }

}
