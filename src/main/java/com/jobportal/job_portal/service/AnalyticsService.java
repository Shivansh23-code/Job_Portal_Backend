package com.jobportal.job_portal.service;

import com.jobportal.job_portal.model.Analytics;
import com.jobportal.job_portal.repository.AnalyticsRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AnalyticsService {

    private final AnalyticsRepository analyticsRepository;

    public AnalyticsService(AnalyticsRepository analyticsRepository) {
        this.analyticsRepository = analyticsRepository;
    }

    public void trackEvent(String eventType, Long userId) {
        Analytics analytics = new Analytics(eventType, userId, LocalDateTime.now());
        analyticsRepository.save(analytics);
    }

    public long getEventCount(String eventType) {
        return analyticsRepository.countByEventType(eventType);
    }
}
