package com.jobportal.job_portal.service;


import com.jobportal.job_portal.model.Application;
import com.jobportal.job_portal.repository.ApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {
    private final ApplicationRepository repo;

    public ApplicationService(ApplicationRepository repo) {
        this.repo = repo;
    }

    public Application apply(Application a) {
        a.setStatus("APPLIED");
        return repo.save(a);
    }

    public List<Application> forStudent(Long studentId) {
        return repo.findByStudentId(studentId);
    }

    public List<Application> forJob(Long jobId) {
        return repo.findByJobId(jobId);
    }
}
