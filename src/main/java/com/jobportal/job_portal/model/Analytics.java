package com.jobportal.job_portal.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "analytics")
public class Analytics {

    // getters & setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String eventType;
    private Long userId;
    private LocalDateTime eventTime;

    public Analytics() {}

    public Analytics(String eventType, Long userId, LocalDateTime eventTime) {
        this.eventType = eventType;
        this.userId = userId;
        this.eventTime = eventTime;
    }

}
