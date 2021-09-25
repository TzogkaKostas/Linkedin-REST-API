package com.example.linkedin.Controller;

import com.example.linkedin.MapStruct.DTO.ApplicationDto;
import com.example.linkedin.MapStruct.DTO.ChatDto;
import com.example.linkedin.MapStruct.DTO.ConnectionUserDto;
import com.example.linkedin.MapStruct.DTO.JobDto;
import com.example.linkedin.Service.JobServiceImpl;
import org.apache.mahout.cf.taste.common.TasteException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@CrossOrigin
@RequestMapping(value = "job")
public class JobController {

    private final JobServiceImpl jobServiceImpl;

    @Autowired
    public JobController(JobServiceImpl jobServiceImpl) {
        this.jobServiceImpl = jobServiceImpl;
    }

    @GetMapping(value = "/{userId}")
    public List<JobDto> getJobs(@PathVariable Integer userId) throws TasteException {
        return jobServiceImpl.getJobs(userId);
    }

    @GetMapping(value = {"/", ""})
    public List<JobDto> getJobsByCreator(@RequestParam String userCreator) {
        return jobServiceImpl.getJobsByCreator(Integer.parseInt(userCreator));
    }

    @PostMapping(value = {"", "/"})
    public ResponseEntity<String> saveJob(@RequestBody JobDto jobDto) {
        if (jobDto.getUserIdCreator() == null)
            return new ResponseEntity<>("userIdCreator is required", HttpStatus.BAD_REQUEST);

        if (jobServiceImpl.saveJob(jobDto) != 1)
            return new ResponseEntity<>("education already exists", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/application/{jobId}")
    public List<ConnectionUserDto> getUsers(@PathVariable Integer jobId) {
        return jobServiceImpl.getUsers(jobId);
    }

    @PostMapping(value = "/application")
    public ResponseEntity<String> saveApplication(@RequestBody ApplicationDto applicationDto) {
        if (applicationDto.getJobId() == null || applicationDto.getUserId() == null)
            return new ResponseEntity<>("jobId and userId are required", HttpStatus.BAD_REQUEST);

        if (jobServiceImpl.saveApplication(applicationDto) != 1)
            return new ResponseEntity<>("jobId or userId doesn't exist", HttpStatus.CONFLICT);

        return ResponseEntity.ok("OK");
    }


}
