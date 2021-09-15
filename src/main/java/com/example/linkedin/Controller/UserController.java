package com.example.linkedin.Controller;

import com.example.linkedin.MapStruct.DTO.*;
import com.example.linkedin.Service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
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

    @GetMapping(value = "/{userId}/educations")
    public List<EducationDto> getEducations(@PathVariable Integer userId) {
        return userServiceImpl.getEducations(userId);
    }

    @GetMapping(value = "/{userId}/experiences")
    public List<ExperienceDto> getExperiences(@PathVariable Integer userId) {
        return userServiceImpl.getExperiences(userId);
    }

    @GetMapping(value = "/{userId}/certifications")
    public List<CertificationDto> getCertifications(@PathVariable Integer userId) {
        return userServiceImpl.getCertifications(userId);
    }

    @PostMapping(value = "/education")
    public ResponseEntity<String> saveEducation(@RequestBody EducationDto educationDto) {
        if (educationDto.getUserId() == null)
            return new ResponseEntity<>("userId is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.saveEducation(educationDto) != 1)
            return new ResponseEntity<>("education already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @PostMapping(value = "/experience")
    public ResponseEntity<String> saveExperience(@RequestBody ExperienceDto experienceDto) {
        if (experienceDto.getUserId() == null)
            return new ResponseEntity<>("userId is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.saveExperience(experienceDto) != 1)
            return new ResponseEntity<>("experience already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @PostMapping(value = "/certification")
    public ResponseEntity<String> saveCertification(@RequestBody CertificationDto certificationDto) {
        if (certificationDto.getUserId() == null)
            return new ResponseEntity<>("userId is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.saveCertification(certificationDto) != 1)
            return new ResponseEntity<>("certification already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @PatchMapping(value = "/education")
    public ResponseEntity<String> updateEducation(@RequestBody EducationDto educationDto) {
        if (educationDto.getEducationId() == null)
            return new ResponseEntity<>("educationId is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.updateEducation(educationDto) != 1)
            return new ResponseEntity<>("experience not found", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @PatchMapping(value = "/experience")
    public ResponseEntity<String> updateExperience(@RequestBody ExperienceDto experienceDto) {
        if (experienceDto.getExperienceId() == null)
            return new ResponseEntity<>("experienceId is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.updateExperience(experienceDto) != 1)
            return new ResponseEntity<>("experience not found", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @PatchMapping(value = "/certification")
    public ResponseEntity<String> updateCertification(@RequestBody CertificationDto certificationDto) {
        if (certificationDto.getCertificationId() == null)
            return new ResponseEntity<>("certificationId is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.updateCertification(certificationDto) != 1)
            return new ResponseEntity<>("certification not found", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @DeleteMapping(value = "/education/{educationId}")
    public ResponseEntity<String> deleteEducation(@PathVariable Integer educationId) {
        if (userServiceImpl.deleteEducation(educationId) != 1)
            return new ResponseEntity<>("educationId not found", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @DeleteMapping(value = "/experience/{experienceId}")
    public ResponseEntity<String> deleteExperience(@PathVariable Integer experienceId) {
        if (userServiceImpl.deleteExperience(experienceId) != 1)
            return new ResponseEntity<>("experienceId not found", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @DeleteMapping(value = "/certification/{certificationId}")
    public ResponseEntity<String> deleteCertification(@PathVariable Integer certificationId) {
        if (userServiceImpl.deleteCertification(certificationId) != 1)
            return new ResponseEntity<>("certificationId not found", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/{userId}")
    public Optional<UserDto> getUser(@PathVariable Integer userId) {
        return userServiceImpl.getUser(userId);
    }

    @GetMapping(value = {"", "/"})
    public Optional<UserDto> getUser(@RequestParam("username") String username,
                                     @RequestParam("password") String password)
    {
        return userServiceImpl.getUser(username, password);
    }


    @PatchMapping(value = {"", "/"})
    public ResponseEntity<String> updateUser(@RequestBody UserDto userDto) {
        if (userDto.getUserId() == null)
            return new ResponseEntity<>("userId is required", HttpStatus.BAD_REQUEST);

        if (userServiceImpl.updateUser(userDto) != 1)
            return new ResponseEntity<>("user not found", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @PostMapping(value = "/{userId}/image")
    public ResponseEntity<String> saveUserImage(@PathVariable("userId") Integer userId,
                                            @RequestParam("imageFile") MultipartFile file)
            throws IOException {
        if (userServiceImpl.saveUserImage(userId, file) != 1)
            return new ResponseEntity<>("user not found", HttpStatus.NOT_FOUND);

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/{userId}/image", produces = MediaType.IMAGE_JPEG_VALUE)
    public byte[] getUserImage(@PathVariable Integer userId) throws IOException {
        return userServiceImpl.getUserImage(userId);
    }

    @GetMapping(value = "/image/{multimediaId}", produces = MediaType.IMAGE_JPEG_VALUE)
    public byte[] getMultimedia(@PathVariable Integer multimediaId) throws IOException {
        String imagePath = userServiceImpl.getMultimedia(multimediaId);
        if (imagePath == null)
            return null;

        File file = new File(imagePath);

        return Files.readAllBytes(file.toPath());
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
