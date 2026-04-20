package ch.zhaw.freelancer4u.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ch.zhaw.freelancer4u.model.Job;
import ch.zhaw.freelancer4u.model.JobState;
import ch.zhaw.freelancer4u.repository.JobRepository;

@Service
public class JobService {

    @Autowired
    JobRepository jobRepository;

    public Optional<Job> assignJob(String jobId, String freelancerId) {
        Optional<Job> jobOptional = jobRepository.findById(jobId);

        if (jobOptional.isEmpty()) {
            return Optional.empty();
        }

        Job job = jobOptional.get();

        if (job.getJobState() != JobState.NEW) {
            return Optional.empty();
        }

        job.setJobState(JobState.ASSIGNED);
        job.setFreelancerId(freelancerId);

        Job updatedJob = jobRepository.save(job);
        return Optional.of(updatedJob);
    }

    public Optional<Job> completeJob(String jobId, String freelancerId) {
        Optional<Job> jobOptional = jobRepository.findById(jobId);

        if (jobOptional.isEmpty()) {
            return Optional.empty();
        }

        Job job = jobOptional.get();

        if (job.getJobState() != JobState.ASSIGNED) {
            return Optional.empty();
        }

        if (!job.getFreelancerId().equals(freelancerId)) {
            return Optional.empty();
        }

        job.setJobState(JobState.DONE);

        Job updatedJob = jobRepository.save(job);
        return Optional.of(updatedJob);
    }
}