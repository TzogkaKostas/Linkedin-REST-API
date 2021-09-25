package com.example.linkedin.Service;

import com.example.linkedin.MapStruct.DTO.*;
import com.example.linkedin.MapStruct.Mapper.MapStructMapper;
import com.example.linkedin.Model.*;
import com.example.linkedin.Repository.JobRepository;
import com.example.linkedin.Repository.PreferenceRepository;
import com.example.linkedin.Repository.UserRepository;
import org.apache.mahout.cf.taste.common.TasteException;
import org.apache.mahout.cf.taste.impl.common.FastByIDMap;
import org.apache.mahout.cf.taste.impl.model.GenericDataModel;
import org.apache.mahout.cf.taste.impl.model.GenericPreference;
import org.apache.mahout.cf.taste.impl.model.GenericUserPreferenceArray;
import org.apache.mahout.cf.taste.impl.recommender.svd.Factorizer;
import org.apache.mahout.cf.taste.impl.recommender.svd.SVDPlusPlusFactorizer;
import org.apache.mahout.cf.taste.impl.recommender.svd.SVDRecommender;
import org.apache.mahout.cf.taste.model.DataModel;
import org.apache.mahout.cf.taste.model.PreferenceArray;
import org.apache.mahout.cf.taste.recommender.RecommendedItem;
import org.apache.mahout.cf.taste.recommender.Recommender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.*;

@Service
public class JobServiceImpl implements JobService {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final PreferenceRepository preferenceRepository;
    private final EntityManager entityManager;

    @Autowired
    public JobServiceImpl(UserRepository userRepository, JobRepository jobRepository, PreferenceRepository preferenceRepository, EntityManager entityManager) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
        this.preferenceRepository = preferenceRepository;
        this.entityManager = entityManager;
    }

    public List<JobDto> getJobs(Integer userId) throws TasteException {
        Optional<User> user = userRepository.findById(userId);
        if (!user.isPresent())
            return Collections.emptyList();

        List<Job> jobs = jobRepository.findAllByUserCreatorIn(user.get().getConnections());

        jobs.addAll(getRecommendedJobs(userId, 2));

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

        savePreference(applicationDto.getUserId(), applicationDto.getJobId(), 10);

        return 1;
    }

    private List<Job> getRecommendedJobs(Integer userId, Integer howMany) throws TasteException {
        List<User> users = userRepository.findAll();
        List<Job> jobs = jobRepository.findAll();

        if (jobs.isEmpty())
            return Collections.emptyList();

        FastByIDMap<PreferenceArray> userData = new FastByIDMap<PreferenceArray>();

        for (User user : users) {
            List<GenericPreference> prefList = new ArrayList<>();

            for (Job job : jobs) {
                Optional<Preference> userPreference = preferenceRepository.findByUserAndJob(user, job);
                Integer value = 0;
                if (userPreference.isPresent())
                    value = userPreference.get().getValue();

                prefList.add(new GenericPreference(user.getUserId(), job.getJobId(), value));
            }

            userData.put(user.getUserId(), new GenericUserPreferenceArray(prefList));

        }

        DataModel dataModel = new GenericDataModel(userData);

        Factorizer factorizer = new SVDPlusPlusFactorizer(dataModel, 4, 100);

        Recommender recommender = new SVDRecommender(dataModel, factorizer);

        howMany  = Math.min(jobs.size(), howMany);

        List<RecommendedItem> recommendedItems = recommender.recommend(userId, howMany);

        List<Job> recommendedJobs = new ArrayList<>();

        for (RecommendedItem recommendedItem : recommendedItems) {
            System.out.println(recommendedItem);
            Optional<Job> job = jobRepository.findById((int) recommendedItem.getItemID());
            if (job.isPresent())
                recommendedJobs.add(job.get());
        }

        return recommendedJobs;
    }

    private void savePreference(Integer userId, Integer jobId, Integer value) {
        Preference preference = new Preference();

        User user = entityManager.getReference(User.class, userId);
        preference.setUser(user);

        Job job = entityManager.getReference(Job.class, jobId);
        preference.setJob(job);

        preference.setValue(value);

        preferenceRepository.save(preference);
    }


}
