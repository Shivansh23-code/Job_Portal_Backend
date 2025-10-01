package com.jobportal.job_portal.service;

import com.jobportal.job_portal.model.Job;
import com.jobportal.job_portal.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {
    private final JobRepository repo;

    public JobService(JobRepository repo) {
        this.repo = repo;
    }

    public Job createJob(Job job) {
        return repo.save(job);
    }

    public List<Job> listJobs() {
        return repo.findAll();
    }

    public Optional<Job> getJob(Long id) {
        return repo.findById(id);
    }

    public void deleteJob(Long id) {
        repo.deleteById(id);
    }
}

