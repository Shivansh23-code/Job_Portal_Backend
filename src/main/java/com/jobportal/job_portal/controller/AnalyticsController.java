package com.jobportal.job_portal.controller;

import com.jobportal.job_portal.service.AnalyticsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/count")
    public long getEventCount(@RequestParam String eventType) {
        return analyticsService.getEventCount(eventType);
    }
}
