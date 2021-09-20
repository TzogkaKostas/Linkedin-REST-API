package com.example.linkedin.Service;

import com.example.linkedin.MapStruct.DTO.*;
import com.example.linkedin.MapStruct.Mapper.MapStructMapper;
import com.example.linkedin.Model.Chat;
import com.example.linkedin.Model.Job;
import com.example.linkedin.Model.Message;
import com.example.linkedin.Model.User;
import com.example.linkedin.Repository.JobRepository;
import com.example.linkedin.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class JobServiceImpl implements JobService {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final EntityManager entityManager;


    @Autowired
    public JobServiceImpl(UserRepository userRepository, EntityManager entityManager, JobRepository jobRepository) {
        this.userRepository = userRepository;
        this.entityManager = entityManager;
        this.jobRepository = jobRepository;
    }

    public List<JobDto> getJobs(Integer userId) {
        Optional<User> user = userRepository.findById(userId);
        if (!user.isPresent())
            return Collections.emptyList();

        List<Job> jobs = jobRepository.findAllByUserCreatorIn(user.get().getConnections());

        // TODO: Add connected jobs with matrix multiplication

        return MapStructMapper.INSTANCE.jobsToJobsDto(jobs);
    }

    public List<JobDto> getJobsByCreator(Integer userId) {
        Optional<User> user = userRepository.findById(userId);
        if (!user.isPresent())
            return Collections.emptyList();

        List<Job> jobs = jobRepository.findAllByUserCreator(user.get());

        return MapStructMapper.INSTANCE.jobsToJobsDto(jobs);
    }

    public int saveJob(JobDto jobDto) {
        Job job = MapStructMapper.INSTANCE.jobDtoToJob(jobDto);
        User user = entityManager.getReference(User.class, jobDto.getUserIdCreator());
        job.setUserCreator(user);

        jobRepository.save(job);

        return 1;
    }

    public List<ConnectionUserDto> getUsers(Integer jobId) {
        Optional<Job> job = jobRepository.findById(jobId);
        if (!job.isPresent())
            return Collections.emptyList();

        return MapStructMapper.INSTANCE.usersToConnectionUsersDto(job.get().getApplications());
    }

    public int saveApplication(ApplicationDto applicationDto) {
        Optional<User> user = userRepository.findById(applicationDto.getUserId());
        if (!user.isPresent())
            return -1;

        Optional<Job> job = jobRepository.findById(applicationDto.getJobId());
        if (!job.isPresent())
            return -1;

        job.get().insertUser(user.get());

        jobRepository.save(job.get());

        return 1;
    }


}
