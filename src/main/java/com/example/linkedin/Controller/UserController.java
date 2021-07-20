package com.example.linkedin.Controller;

import com.example.linkedin.Model.Certification;
import com.example.linkedin.Model.Education;
import com.example.linkedin.Model.Experience;
import com.example.linkedin.Service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import com.example.linkedin.Model.User;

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
    public ResponseEntity<String> signUp(@RequestBody User user) {
        if (userServiceImpl.saveUser(user) == -1)
            return new ResponseEntity<>("email already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @PostMapping(value = "/education")
    public ResponseEntity<String> createEducation(@RequestBody Education education) {
        if (userServiceImpl.saveEducation(education) != 1)
            return new ResponseEntity<>("education already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @PostMapping(value = "/experience")
    public ResponseEntity<String> saveExperience(@RequestBody Experience experience) {
        if (userServiceImpl.saveExperience(experience) != 1)
            return new ResponseEntity<>("experience already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @PostMapping(value = "/certification")
    public ResponseEntity<String> saveCertification(@RequestBody Certification certification) {

        System.out.println(certification);

        if (userServiceImpl.saveCertification(certification) != 1)
            return new ResponseEntity<>("experience already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

}
