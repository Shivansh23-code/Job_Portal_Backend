package com.jobportal.job_portal.repository;

import com.jobportal.job_portal.model.Analytics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnalyticsRepository extends JpaRepository<Analytics, Long> {
    long countByEventType(String eventType);
}
