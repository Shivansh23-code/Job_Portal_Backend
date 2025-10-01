package com.jobportal.job_portal.controller;

import com.jobportal.job_portal.model.Application;
import com.jobportal.job_portal.service.ApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/applications")
public class ApplicationController {
    private final ApplicationService service;
    public ApplicationController(ApplicationService service) { this.service = service; }

    @PostMapping("/apply")
    public ResponseEntity<Application> apply(@RequestBody Application a) {
        return ResponseEntity.ok(service.apply(a));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> forStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(service.forStudent(studentId));
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<?> forJob(@PathVariable Long jobId) {
        return ResponseEntity.ok(service.forJob(jobId));
    }
}
