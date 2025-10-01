package com.jobportal.job_portal.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long jobId;
    private Long studentId;
    private String resumeUrl;
    private String status; // APPLIED / SHORTLISTED / REJECTED
}
